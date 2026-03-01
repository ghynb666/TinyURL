package com.tinyurl.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * URL映射实体类
 * 存储短链接与原始链接的映射关系
 */
@Data
@Entity
@Table(name = "url_mapping")
public class UrlMapping {
    
    /** 主键ID，自增 */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** 原始URL地址，最大长度2048 */
    @Column(name = "original_url", nullable = false, length = 2048)
    private String originalUrl;

    /** 短链接编码，由Base62算法生成，唯一索引 */
    @Column(name = "short_code", nullable = false, unique = true, length = 10)
    private String shortCode;

    /** 创建时间 */
    @Column(name = "create_time", nullable = false)
    private LocalDateTime createTime;

    /** 过期时间，为空表示永不过期 */
    @Column(name = "expire_time")
    private LocalDateTime expireTime;

    /** 访问次数统计 */
    @Column(name = "visit_count")
    private Integer visitCount = 0;

    /**
     * JPA生命周期回调，持久化前自动设置创建时间
     */
    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
    }
}
