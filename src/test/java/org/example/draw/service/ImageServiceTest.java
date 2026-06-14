package org.example.draw.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * ImageService 单元测试
 * 重点测试 parseSize 解析逻辑（纯函数，不需要 Spring 容器）
 */
@DisplayName("ImageService 单元测试")
class ImageServiceTest {

    /**
     * 测试 parseSize：正常尺寸字符串
     */
    @ParameterizedTest
    @CsvSource({
            "1024x1024, 1024, 1024",
            "1024x768,  1024, 768",
            "768x1024,  768,  1024",
            "512x512,   512,  512",
            "1920x1080, 1920, 1080",
    })
    @DisplayName("parseSize - 正常解析各种尺寸")
    void parseSize_shouldParseCorrectly(String input, int expectedW, int expectedH) {
        int[] result = ImageService.parseSize(input);
        assertThat(result[0]).isEqualTo(expectedW);
        assertThat(result[1]).isEqualTo(expectedH);
    }

    /**
     * 测试 parseSize：边界情况
     */
    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("parseSize - null/空字符串返回默认值")
    void parseSize_shouldReturnDefaultWhenNullOrEmpty(String input) {
        int[] result = ImageService.parseSize(input);
        assertThat(result[0]).isEqualTo(1024);
        assertThat(result[1]).isEqualTo(1024);
    }

    /**
     * 测试 parseSize：非法格式
     */
    @Test
    @DisplayName("parseSize - 非法格式返回默认值")
    void parseSize_shouldReturnDefaultForInvalidFormat() {
        int[] result1 = ImageService.parseSize("abc");
        assertThat(result1[0]).isEqualTo(1024);
        assertThat(result1[1]).isEqualTo(1024);

        int[] result2 = ImageService.parseSize("1024");
        assertThat(result2[0]).isEqualTo(1024);
        assertThat(result2[1]).isEqualTo(1024);

        int[] result3 = ImageService.parseSize("axb");
        assertThat(result3[0]).isEqualTo(1024);
        assertThat(result3[1]).isEqualTo(1024);
    }
}
