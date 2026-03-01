package com.tinyurl.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 访问日志实体类
 * 记录每次短链接访问的详细信息，用于统计分析
 */
@Data
@Entity
@Table(name = "access_log")
public class AccessLog {
    
    /** 主键ID，自增 */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 短链接编码，关联url_mapping表 */
    @Column(name = "short_code", nullable = false, length = 10)
    private String shortCode;

    /** 访问者IP地址 */
    @Column(name = "ip_address", length = 50)
    private String ipAddress;

    /** 访问者浏览器User-Agent */
    @Column(name = "user_agent", length = 500)
    private String userAgent;

    /** 访问时间 */
    @Column(name = "access_time", nullable = false)
    private LocalDateTime accessTime;

    /**
     * JPA生命周期回调，持久化前自动设置访问时间
     */
    @PrePersist
    protected void onCreate() {
        accessTime = LocalDateTime.now();
    }
}
