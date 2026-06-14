package org.example.draw.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;

@Service
public class ChatService {
    private final ChatClient chatClient;
    public ChatService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }
    public String talk(String userId,String message){
        return chatClient.prompt()
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID,userId))//动态添加请求参数
                .user(message)
                .call()
                .content();
    }
}
