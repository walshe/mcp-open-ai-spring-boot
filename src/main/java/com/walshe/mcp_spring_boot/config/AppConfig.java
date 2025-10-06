package com.walshe.mcp_spring_boot.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public ChatClient chatClientBuilder2(ChatClient.Builder chatClientBuilder) {
        return chatClientBuilder.defaultSystem("You are an educational tutor. Explain concepts clearly and simply").build();
    }
}
