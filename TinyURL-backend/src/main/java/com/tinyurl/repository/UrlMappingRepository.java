package com.tinyurl.repository;

import com.tinyurl.entity.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * URL映射数据访问层
 * 继承JpaRepository提供基础CRUD操作
 */
@Repository
public interface UrlMappingRepository extends JpaRepository<UrlMapping, Long> {
    
    /**
     * 根据短链接编码查询映射记录
     * @param shortCode 短链接编码
     * @return Optional包装的UrlMapping对象
     */
    Optional<UrlMapping> findByShortCode(String shortCode);
    
    /**
     * 检查短链接编码是否已存在
     * @param shortCode 短链接编码
     * @return 存在返回true，否则返回false
     */
    boolean existsByShortCode(String shortCode);
}
