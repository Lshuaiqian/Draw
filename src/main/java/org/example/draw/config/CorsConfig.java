package org.example.draw.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOriginPatterns("*")       // 允许所有来源（开发环境）
                        .allowedMethods("*")               // 允许所有 HTTP 方法
                        .allowedHeaders("*");              // 允许所有请求头
                        // 注意：不允许 credentials，否则不能与 * 通配符同时使用
            }
        };
    }
}
