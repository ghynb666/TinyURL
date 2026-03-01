package com.tinyurl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 短链接服务启动类
 * 
 * @SpringBootApplication 组合注解，包含：
 * - @Configuration: 标识为配置类
 * - @EnableAutoConfiguration: 启用Spring Boot自动配置
 * - @ComponentScan: 自动扫描当前包及子包下的组件
 */
@SpringBootApplication
public class TinyUrlApplication {
    public static void main(String[] args) {
        SpringApplication.run(TinyUrlApplication.class, args);
    }
}
