package com.tinyurl.repository;

import com.tinyurl.entity.AccessLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 访问日志数据访问层
 * 继承JpaRepository提供基础CRUD操作
 */
@Repository
public interface AccessLogRepository extends JpaRepository<AccessLog, Long> {
    
    /**
     * 根据短链接编码查询访问日志，按访问时间倒序
     * @param shortCode 短链接编码
     * @return 访问日志列表
     */
    List<AccessLog> findByShortCodeOrderByAccessTimeDesc(String shortCode);
    
    /**
     * 统计指定时间后的访问次数
     * @param shortCode 短链接编码
     * @param after 起始时间
     * @return 访问次数
     */
    long countByShortCodeAndAccessTimeAfter(String shortCode, LocalDateTime after);
}
