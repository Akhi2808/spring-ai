package com.example.springai.service;

@Service
public class OpenAIChatService {

    private final ChatClient chatClient;

    private final RealTimeDataTool realTimeDataTool;

    @Autowired
    public OpenAIChatService(ChatClient chatClient, RealTimeDataTool realTimeDataTool) {
        this.chatClient = chatClient;
        this.realTimeDataTool = realTimeDataTool;
    }

    public String getChatResponse(String userMessage) {
       return chatClient.
       prompt(userMessage)
        .tools(realTimeDataTool)
        .call()
        .content();
    }


}
