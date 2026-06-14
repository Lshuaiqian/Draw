package org.example.draw.controller;

import org.example.draw.service.ChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    private final ChatService chatService;

    public Controller(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/ai/chat")
    public String chat(
            @RequestParam String conversationId,
            @RequestParam(defaultValue = "你好，请介绍一下你自己") String message) {
        return chatService.talk(conversationId, message);
    }
}
