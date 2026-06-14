package org.example.draw.service;

import org.springframework.ai.image.Image;
import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ImageService {
    private final ImageModel imageModel;

    @Value("${app.image.model}")
    private String defaultModel;

    public ImageService(ImageModel imageModel) {
        this.imageModel = imageModel;
    }

    public Image generate(String prompt) {
        return generate(prompt, defaultModel, 1024, 1024);
    }

    public Image generate(String prompt, String model) {
        return generate(prompt, model, 1024, 1024);
    }

    public Image generate(String prompt, String model, int width, int height) {
        OpenAiImageOptions options = OpenAiImageOptions.builder()
                .model(model)
                .N(1)
                .height(height)
                .width(width)
                .build();

        ImagePrompt imagePrompt = new ImagePrompt(prompt, options);
        ImageResponse response = imageModel.call(imagePrompt);
        return response.getResult().getOutput();
    }

    public String getDefaultModel() {
        return defaultModel;
    }

    public static int[] parseSize(String size) {
        if (size == null || size.isEmpty()) {
            return new int[]{1024, 1024};
        }
        String[] parts = size.split("x");
        if (parts.length != 2) {
            return new int[]{1024, 1024};
        }
        try {
            return new int[]{Integer.parseInt(parts[0]), Integer.parseInt(parts[1])};
        } catch (NumberFormatException e) {
            return new int[]{1024, 1024};
        }
    }
}
