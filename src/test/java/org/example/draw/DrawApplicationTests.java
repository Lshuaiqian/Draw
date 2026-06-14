package org.example.draw;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

/**
 * 应用集成测试 — 使用本地 MySQL
 *
 * 前置条件：
 * 1. MySQL 服务运行在 localhost:3306
 * 2. 存在 my_ai_memory 数据库（或通过测试配置指向其他库）
 */
@SpringBootTest
@TestPropertySource(properties = {
        // 测试环境使用同一个 MySQL 数据库
        "spring.datasource.url=jdbc:mysql://localhost:3306/my_ai_memory?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false",
        "spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver",
        "spring.datasource.username=root",
        "spring.datasource.password=123456",
        // 不自动初始化 JDBC chat memory 表（手动管理）
        "spring.ai.openai.chat.memory.repository.jdbc.initialize-schema=never",
        // 测试用假 API Key（仅验证上下文加载，不调用真实 API）
        "spring.ai.openai.api-key=fake-test-key",
        "app.image.api-key=fake-test-key",
        "app.system-prompt=You are a helpful assistant for testing",
        "app.image.model=test-model",
})
@DisplayName("Draw 应用集成测试 - MySQL")
class DrawApplicationTests {

    @Test
    @DisplayName("Spring 上下文加载成功")
    void contextLoads() {
        // 验证所有 Bean 能正常创建和注入
    }
}
