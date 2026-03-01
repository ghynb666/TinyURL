package com.tinyurl.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import java.util.concurrent.TimeUnit;

/**
 * Redis缓存服务
 * 负责热门链接的缓存管理和访问计数
 */
@Service
@RequiredArgsConstructor
public class CacheService {
    
    private final StringRedisTemplate redisTemplate;
    
    /** URL缓存Key前缀 */
    private static final String URL_CACHE_PREFIX = "url:";
    
    /** 访问计数Key前缀 */
    private static final String VISIT_COUNT_PREFIX = "visit:";
    
    /** 缓存过期时间（小时） */
    private static final long CACHE_EXPIRE_HOURS = 24;
    
    /** 热门链接阈值：24小时内访问超过此数量则缓存 */
    private static final int HOT_LINK_THRESHOLD = 10;

    /**
     * 缓存短链接与原始URL的映射
     * @param shortCode 短链接编码
     * @param originalUrl 原始URL
     */
    public void cacheUrl(String shortCode, String originalUrl) {
        String key = URL_CACHE_PREFIX + shortCode;
        redisTemplate.opsForValue().set(key, originalUrl, CACHE_EXPIRE_HOURS, TimeUnit.HOURS);
    }

    /**
     * 获取缓存的原始URL
     * @param shortCode 短链接编码
     * @return 原始URL，不存在返回null
     */
    public String getCachedUrl(String shortCode) {
        String key = URL_CACHE_PREFIX + shortCode;
        return redisTemplate.opsForValue().get(key);
    }

    /**
     * 增加访问计数
     * 首次访问时设置过期时间
     * @param shortCode 短链接编码
     */
    public void incrementVisitCount(String shortCode) {
        String key = VISIT_COUNT_PREFIX + shortCode;
        Long count = redisTemplate.opsForValue().increment(key);
        if (count != null && count == 1) {
            redisTemplate.expire(key, CACHE_EXPIRE_HOURS, TimeUnit.HOURS);
        }
    }

    /**
     * 获取访问计数
     * @param shortCode 短链接编码
     * @return 访问次数
     */
    public long getVisitCount(String shortCode) {
        String key = VISIT_COUNT_PREFIX + shortCode;
        String count = redisTemplate.opsForValue().get(key);
        return count != null ? Long.parseLong(count) : 0;
    }

    /**
     * 判断是否为热门链接
     * @param shortCode 短链接编码
     * @return 是热门链接返回true
     */
    public boolean isHotLink(String shortCode) {
        return getVisitCount(shortCode) > HOT_LINK_THRESHOLD;
    }

    /**
     * 删除缓存
     * @param shortCode 短链接编码
     */
    public void deleteCache(String shortCode) {
        redisTemplate.delete(URL_CACHE_PREFIX + shortCode);
    }
}
