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

    private final ChatClient hrOpenAiChatClient;

    public ChatController(@Qualifier("openAiChatClient") ChatClient openAiChatClient,
                          @Qualifier("ollamaChatClient") ChatClient ollamaChatClient,
                          @Qualifier("hrOpenAiChatClient") ChatClient hrOpenAiChatClient) {
        this.openAiChatClient = openAiChatClient;
        this.ollamaChatClient = ollamaChatClient;
        this.hrOpenAiChatClient = hrOpenAiChatClient;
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
        return hrOpenAiChatClient.prompt()
                .user(message)
                .call()
                .content();
    }
}
