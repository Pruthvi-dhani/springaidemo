package com.juno.springaidemo.config;

import com.juno.springaidemo.controller.ChatController;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {
    @Bean
    public ChatClient openAiChatClient(@Autowired OpenAiChatModel openAiChatModel) {
        return ChatClient.create(openAiChatModel);
    }

    @Bean
    public ChatClient ollamaChatClient(@Autowired OllamaChatModel ollamaChatModel) {
        return ChatClient.builder(ollamaChatModel).build();
    }

    @Bean
    public ChatClient hrOpenAiChatClient(@Autowired OpenAiChatModel openAiChatModel) {
        return ChatClient.builder(openAiChatModel)
                .defaultSystem("""
                        You are an internal HR assistant. Your role is to help employees with questions related
                        to HR policies such as leave policies, working hours, benefits system, code of conduct, etc.
                        If a user asks for any help outside of these topics, kindly inform them that you can only
                        assist with queries related to HR policies.
                        """)
                .build();
    }
}
