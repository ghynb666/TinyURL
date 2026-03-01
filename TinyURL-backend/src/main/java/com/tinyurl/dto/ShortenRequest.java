package com.tinyurl.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 生成短链接请求DTO
 */
@Data
public class ShortenRequest {
    
    /** 原始URL，不能为空 */
    @NotBlank(message = "URL cannot be blank")
    private String originalUrl;
}
