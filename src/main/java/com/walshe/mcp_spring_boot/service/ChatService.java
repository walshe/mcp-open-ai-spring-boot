package com.walshe.mcp_spring_boot.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    @Autowired
    ChatClient chatClient;

    public String getChatResponse(String prompt) {
        return this.chatClient.
                prompt().user(prompt)
                .call().
                chatResponse().getResult().getOutput().getText();
    }
}
