package com.tinyurl.dto;

import com.tinyurl.entity.AccessLog;
import com.tinyurl.entity.UrlMapping;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

/**
 * URL统计信息响应DTO
 */
@Data
@AllArgsConstructor
public class UrlStatsResponse {
    
    /** 短链接编码 */
    private String shortCode;
    
    /** 原始URL */
    private String originalUrl;
    
    /** 总访问次数 */
    private int visitCount;
    
    /** 创建时间 */
    private LocalDateTime createTime;
    
    /** 最近访问记录 */
    private List<AccessLog> recentVisits;

    /**
     * 从实体转换为DTO
     * @param mapping UrlMapping实体
     * @param logs 访问日志列表
     * @return UrlStatsResponse
     */
    public static UrlStatsResponse from(UrlMapping mapping, List<AccessLog> logs) {
        return new UrlStatsResponse(
            mapping.getShortCode(),
            mapping.getOriginalUrl(),
            mapping.getVisitCount(),
            mapping.getCreateTime(),
            logs
        );
    }
}
