package com.tinyurl.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * 生成短链接响应DTO
 */
@Data
@AllArgsConstructor
public class ShortenResponse {
    
    /** 短链接编码 */
    private String shortCode;
    
    /** 完整短链接URL */
    private String shortUrl;
    
    /** 原始URL */
    private String originalUrl;
}
