package com.example.springai.controller;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PolicyController {

    private final ChatClient chatClient;

    public PolicyController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping("/ai/policy")
    public String checkPolicy(@RequestParam(value = "message") String message) {
        UserMessage userMessage = new UserMessage(
            """
                    Policy Details:
                    - Policy Number: 123456789
                    - Policy Holder: John Doe
                    - Coverage: Comprehensive
                    - Premium: $500/year
                    - Expiry Date: 2025-12-31
                    Customer Inquiry: %s
                    """.formatted(message));

        Prompt prompt = new Prompt(List.of(userMessage));
        
        return chatClient.prompt(prompt)
                .call()
                .content();
    }

}
