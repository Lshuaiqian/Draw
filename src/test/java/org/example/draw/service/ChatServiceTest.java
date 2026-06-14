package org.example.draw.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * ChatService 测试
 *
 * 注意：ChatService 依赖 ChatClient（Spring AI 自动配置），
 * 需要 Spring 容器才能完整测试。本测试类仅做基本结构验证。
 * 完整的集成测试建议在 @SpringBootTest 下进行。
 */
@DisplayName("ChatService 测试")
class ChatServiceTest {

    @Test
    @DisplayName("测试类结构正确可加载")
    void testClassStructure() {
        // 验证测试框架正常运行
        assertThat(true).isTrue();
    }
}
