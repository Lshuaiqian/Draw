package org.example.draw.config;

import org.springframework.ai.image.ImageModel;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.api.OpenAiImageApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * ========================================
 * 图片生成 AI 配置类
 * ========================================
 *
 * 【为什么需要手动创建 Bean？】
 * Spring Boot 自动配置会根据 spring.ai.openai.* 创建一个全局的 OpenAiImageModel，
 * 但这个自动创建的 Bean 指向的是 Chat 的 base-url（即 DeepSeek：api.deepseek.com）。
 * DeepSeek 不支持图片生成，所以我们需要"绕过"自动配置，
 * 手动创建一个指向硅基流动（SiliconFlow）的 ImageModel Bean。
 *
 * 【架构原理】
 * Spring 容器中同时存在两个与 OpenAI API 相关的 Bean：
 * ┌──────────────────────────────────────────────────────┐
 * │  自动配置（Chat 分支）       │  手动配置（Image 分支） │
 * │  OpenAiApi → DeepSeek       │  OpenAiImageApi → 硅基  │
 * │      ↓                       │      ↓                  │
 * │  ChatModel → ChatClient     │  ImageModel             │
 * └──────────────────────────────────────────────────────┘
 * 两个 Bean 互不干扰，各自走各自的 API 端点。
 *
 * @see AiConfig Chat 配置类（对比学习）
 */
@Configuration
public class ImageAiConfig {

    /**
     * 硅基流动的 API Key
     * 从 application.yaml 的 app.image.api-key 读取
     * 注册地址：https://siliconflow.cn
     */
    @Value("${app.image.api-key}")
    private String apiKey;

    /**
     * 硅基流动的 API 基础地址
     * 格式：https://api.siliconflow.cn
     * Spring AI 会自动拼接 imagesPath（v1/images/generations）
     * 注意：不要带 /v1 后缀，否则会变成 /v1/v1/images/generations
     */
    @Value("${app.image.base-url}")
    private String baseUrl;

    /**
     * 创建图片生成模型 Bean
     *
     * 【执行流程】
     * 1. 构建 OpenAiImageApi —— HTTP 客户端，负责和硅基流动服务器通信
     * 2. 构建 OpenAiImageModel —— 实现 Spring AI 的 ImageModel 接口
     * 3. 注册为 Spring Bean，供 ImageService 注入使用
     *
     * 【OpenAiImageApi 做了什么？】
     * 它封装了底层的 HTTP 通信：
     *   POST {baseUrl}/images/generations
     *   Header: Authorization: Bearer {apiKey}
     *   Body: {"model":"...", "prompt":"...", "n":1, "size":"1024x1024"}
     *
     * @return ImageModel Spring AI 标准图片生成接口
     */
    @Bean
    public ImageModel imageModel() {
        // 第一步：创建 HTTP API 客户端，指向硅基流动
        OpenAiImageApi imageApi = OpenAiImageApi.builder()
                .apiKey(apiKey)       // 认证密钥
                .baseUrl(baseUrl)     // API 基础地址
                .build();

        // 第二步：用这个客户端创建 ImageModel 实例
        return new OpenAiImageModel(imageApi);
    }
}
