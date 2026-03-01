package com.tinyurl.controller;

import com.tinyurl.dto.ShortenRequest;
import com.tinyurl.dto.ShortenResponse;
import com.tinyurl.dto.UrlStatsResponse;
import com.tinyurl.entity.AccessLog;
import com.tinyurl.entity.UrlMapping;
import com.tinyurl.service.UrlService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

/**
 * URL控制器
 * 提供短链接相关的REST API接口
 */
@RestController
@RequiredArgsConstructor
public class UrlController {
    
    private final UrlService urlService;

    /**
     * 生成短链接接口
     * POST /api/url/shorten
     * @param request 包含原始URL的请求体
     * @return 短链接信息
     */
    @PostMapping("/api/url/shorten")
    public ResponseEntity<ShortenResponse> shortenUrl(@Valid @RequestBody ShortenRequest request) {
        UrlMapping mapping = urlService.shortenUrl(request.getOriginalUrl());
        ShortenResponse response = new ShortenResponse(
            mapping.getShortCode(),
            urlService.getShortUrl(mapping.getShortCode()),
            mapping.getOriginalUrl()
        );
        return ResponseEntity.ok(response);
    }

    /**
     * 短链接跳转接口
     * GET /{shortCode}
     * 返回302重定向到原始URL
     * @param shortCode 短链接编码
     * @param request HTTP请求对象，用于获取IP和User-Agent
     * @return 302重定向响应
     */
    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(@PathVariable String shortCode, HttpServletRequest request) {
        String originalUrl = urlService.getOriginalUrl(
            shortCode,
            request.getRemoteAddr(),
            request.getHeader("User-Agent")
        );
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.LOCATION, originalUrl);
        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }

    /**
     * 获取短链接统计信息接口
     * GET /api/url/stats/{shortCode}
     * @param shortCode 短链接编码
     * @return 统计信息，包含最近10条访问记录
     */
    @GetMapping("/api/url/stats/{shortCode}")
    public ResponseEntity<UrlStatsResponse> getStats(@PathVariable String shortCode) {
        UrlMapping mapping = urlService.getUrlStats(shortCode);
        List<AccessLog> logs = urlService.getAccessLogs(shortCode).stream()
                .limit(10)
                .collect(Collectors.toList());
        return ResponseEntity.ok(UrlStatsResponse.from(mapping, logs));
    }

    /**
     * 获取历史记录接口
     * GET /api/url/history
     * @return 所有短链接记录
     */
    @GetMapping("/api/url/history")
    public ResponseEntity<List<UrlMapping>> getHistory() {
        return ResponseEntity.ok(urlService.getHistory());
    }
}
