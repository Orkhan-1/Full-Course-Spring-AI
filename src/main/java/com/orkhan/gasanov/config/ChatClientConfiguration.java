package com.orkhan.gasanov.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfiguration {

    @Bean
    ChatClient chatClient(ChatClient.Builder builder) {
        return builder
                .defaultSystem("You are a helpful assistant in a Spring AI tutorial. " +
                        "Answer clearly and keep responses reasonably concise.")
                .build();
    }
}
