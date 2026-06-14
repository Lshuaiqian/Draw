package org.example.draw.controller;

import org.example.draw.service.ImageService;
import org.springframework.ai.image.Image;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/ai/image")
public class ImageController {

    private final ImageService imageService;

    public ImageController(ImageService imageService) {
        this.imageService = imageService;
    }

    @PostMapping("/generate")
    public Map<String, Object> generate(
            @RequestParam String prompt,
            @RequestParam(required = false) String model,
            @RequestParam(required = false) String size) {

        // 解析尺寸
        int[] wh = ImageService.parseSize(size);
        int width = wh[0];
        int height = wh[1];

        // 确定使用的模型
        String activeModel = (model != null && !model.isEmpty())
                ? model : imageService.getDefaultModel();

        // 调用 Service 生成图片
        Image image = imageService.generate(prompt, activeModel, width, height);

        // 构建结构化的返回结果
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("success", true);
        result.put("url", image.getUrl());           // 图片 CDN 地址
        result.put("b64Json", image.getB64Json());   // Base64 编码（可能为 null）
        result.put("prompt", prompt);                // 回显原始 prompt
        result.put("model", activeModel);            // 实际使用的模型名
        result.put("size", width + "x" + height);    // 实际使用的尺寸

        return result;
    }

    @GetMapping("/models")
    public Map<String, Object> models() {
        java.util.List<Map<String, String>> models = java.util.List.of(
                Map.of("name", "black-forest-labs/FLUX.1-schnell",
                        "price", "$0.0014/张",
                        "desc", "FLUX 快速版，速度和质量的平衡，开发测试首选"),
                Map.of("name", "black-forest-labs/FLUX.1-pro",
                        "price", "$0.014/张",
                        "desc", "FLUX 旗舰版，最高画质"),
                Map.of("name", "black-forest-labs/FLUX.1-dev",
                        "price", "$0.0014/张",
                        "desc", "FLUX 开发版，价格最低，适合大量测试"),
                Map.of("name", "Tongyi-MAI/Z-Image-Turbo",
                        "price", "$0.005/张",
                        "desc", "阿里通义系列，中英双语文字渲染，照片级真实感"),
                Map.of("name", "Qwen/Qwen-Image",
                        "price", "$0.03/张",
                        "desc", "通义千问图像模型，中文语义理解强")
        );

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("models", models);
        return result;
    }
}
