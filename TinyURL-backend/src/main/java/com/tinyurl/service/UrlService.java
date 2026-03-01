package com.tinyurl.service;

import com.tinyurl.entity.AccessLog;
import com.tinyurl.entity.UrlMapping;
import com.tinyurl.exception.UrlNotFoundException;
import com.tinyurl.repository.AccessLogRepository;
import com.tinyurl.repository.UrlMappingRepository;
import com.tinyurl.util.Base62Encoder;
import com.tinyurl.util.UrlValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

/**
 * URL核心业务服务
 * 负责短链接的生成、解析、统计等核心功能
 */
@Service
@RequiredArgsConstructor
public class UrlService {
    
    private final UrlMappingRepository urlMappingRepository;
    private final AccessLogRepository accessLogRepository;
    private final CacheService cacheService;

    /** 应用基础URL，用于拼接完整短链接 */
    @Value("${app.base-url}")
    private String baseUrl;

    /**
     * 生成长链接对应的短链接
     * 流程：校验URL -> 保存记录获取ID -> Base62编码ID生成短码
     * @param originalUrl 原始URL
     * @return UrlMapping实体
     * @throws IllegalArgumentException URL格式不合法
     */
    @Transactional
    public UrlMapping shortenUrl(String originalUrl) {
        // 校验URL格式
        if (!UrlValidator.isValid(originalUrl)) {
            throw new IllegalArgumentException("Invalid URL format");
        }
        // 先保存获取自增ID
        UrlMapping mapping = new UrlMapping();
        mapping.setOriginalUrl(originalUrl);
        mapping.setShortCode("");
        mapping = urlMappingRepository.save(mapping);
        // 将ID编码为短码
        String shortCode = Base62Encoder.encode(mapping.getId());
        mapping.setShortCode(shortCode);
        return urlMappingRepository.save(mapping);
    }

    /**
     * 根据短链接获取原始URL并记录访问
     * 流程：
     * 1. 先查Redis缓存
     * 2. 缓存未命中查数据库
     * 3. 检查是否过期
     * 4. 更新访问计数
     * 5. 记录访问日志
     * 6. 热门链接写入缓存
     * @param shortCode 短链接编码
     * @param ipAddress 访问者IP
     * @param userAgent 访问者User-Agent
     * @return 原始URL
     * @throws UrlNotFoundException 短链接不存在或已过期
     */
    @Transactional
    public String getOriginalUrl(String shortCode, String ipAddress, String userAgent) {
        // 优先从缓存获取
        String cachedUrl = cacheService.getCachedUrl(shortCode);
        if (cachedUrl != null) {
            recordAccess(shortCode, ipAddress, userAgent);
            cacheService.incrementVisitCount(shortCode);
            return cachedUrl;
        }
        // 缓存未命中，查询数据库
        UrlMapping mapping = urlMappingRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new UrlNotFoundException("Short URL not found: " + shortCode));
        // 检查是否过期
        if (mapping.getExpireTime() != null && mapping.getExpireTime().isBefore(LocalDateTime.now())) {
            throw new UrlNotFoundException("Short URL has expired: " + shortCode);
        }
        // 更新访问计数
        mapping.setVisitCount(mapping.getVisitCount() + 1);
        urlMappingRepository.save(mapping);
        // 记录访问日志
        recordAccess(shortCode, ipAddress, userAgent);
        cacheService.incrementVisitCount(shortCode);
        // 热门链接写入缓存
        if (cacheService.isHotLink(shortCode)) {
            cacheService.cacheUrl(shortCode, mapping.getOriginalUrl());
        }
        return mapping.getOriginalUrl();
    }

    /**
     * 记录访问日志
     * @param shortCode 短链接编码
     * @param ipAddress 访问者IP
     * @param userAgent 访问者User-Agent
     */
    private void recordAccess(String shortCode, String ipAddress, String userAgent) {
        AccessLog log = new AccessLog();
        log.setShortCode(shortCode);
        log.setIpAddress(ipAddress);
        log.setUserAgent(userAgent);
        accessLogRepository.save(log);
    }

    /**
     * 获取所有短链接历史记录
     * @return UrlMapping列表
     */
    public List<UrlMapping> getHistory() {
        return urlMappingRepository.findAll();
    }

    /**
     * 获取指定短链接的统计信息
     * @param shortCode 短链接编码
     * @return UrlMapping实体
     * @throws UrlNotFoundException 短链接不存在
     */
    public UrlMapping getUrlStats(String shortCode) {
        return urlMappingRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new UrlNotFoundException("Short URL not found: " + shortCode));
    }

    /**
     * 获取指定短链接的访问日志
     * @param shortCode 短链接编码
     * @return AccessLog列表，按访问时间倒序
     */
    public List<AccessLog> getAccessLogs(String shortCode) {
        return accessLogRepository.findByShortCodeOrderByAccessTimeDesc(shortCode);
    }

    /**
     * 获取完整的短链接URL
     * @param shortCode 短链接编码
     * @return 完整短链接URL
     */
    public String getShortUrl(String shortCode) {
        return baseUrl + "/" + shortCode;
    }
}
