package com.example.springai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.springai.service.OpenAIChatService;

@RestController
public class ChatController {

   private final OpenAIChatService chatService;

   public OpenAIChatController(OpenAIChatService openAIChatService) {
        this.openAIChatService = openAIChatService;
    }

    @GetMapping("/ai/chat")
    public String chat(@RequestParam(value = "message") String message) {
        return chatService.getChatResponse(message);
    }
}