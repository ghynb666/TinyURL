package com.tinyurl.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

/**
 * Redis配置类
 * 配置StringRedisTemplate用于缓存操作
 */
@Configuration
public class RedisConfig {
    
    /**
     * 创建StringRedisTemplate Bean
     * 使用String序列化器，确保Key和Value可读性
     * @param connectionFactory Redis连接工厂（Spring Boot自动配置）
     * @return 配置好的StringRedisTemplate
     */
    @Bean
    public StringRedisTemplate stringRedisTemplate(RedisConnectionFactory connectionFactory) {
        StringRedisTemplate template = new StringRedisTemplate();
        template.setConnectionFactory(connectionFactory);
        // 使用String序列化器，便于在Redis中查看数据
        template.setKeySerializer(new StringRedisSerializer());
        template.setValueSerializer(new StringRedisSerializer());
        return template;
    }
}
