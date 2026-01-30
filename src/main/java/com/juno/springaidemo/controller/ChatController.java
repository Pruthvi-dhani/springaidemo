package com.juno.springaidemo.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatController {
    private final ChatClient openAiChatClient;

    private final ChatClient ollamaChatClient;

    public ChatController(@Qualifier("openAiChatClient") ChatClient openAiChatClient,
                          @Qualifier("ollamaChatClient") ChatClient ollamaChatClient) {
        this.openAiChatClient = openAiChatClient;
        this.ollamaChatClient = ollamaChatClient;

    }

    @GetMapping("/openai/chat")
    public String chatOpenAi(@RequestParam("message") String message) {
        return openAiChatClient.prompt(message).call().content();
    }

    @GetMapping("/ollama/chat")
    public String chatOllama(@RequestParam("message") String message) {
        return ollamaChatClient.prompt(message).call().content();
    }

    @GetMapping("/hrpolicy/chat")
    public String chatOpenAiHrPolicy(@RequestParam("message") String message) {
        return openAiChatClient.prompt()
                .system("""
                        You are an internal HR assistant. Your role is to help employees with questions related
                        to HR policies such as leave policies, working hours, benefits system, code of conduct, etc.
                        If a user asks for any help outside of these topics, kindly inform them that you can only
                        assist with queries related to HR policies.
                        """)
                .user(message)
                .call().content();
    }
}
