package com.example.springai.controller;

@RestController
public class GuideController {

    private final ChatClient chatClient;

    public GuideController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping("/ai/guide")
    public String getGuide(@RequestParam(value = "topic") String topic, @RequestParam(value = "level") String level, @RequestParam(value = "points") int points) {
        

        Prompt prompt = new Prompt(List.of(userMessage));
        
        return chatClient.prompt(prompt)
        .user("Explain me topic"+topic+"with Level"+level+"and points"+points)
                .call()
                .content();
    }


}
