package com.example.springai.config;

@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder) {
       Advisor loggerAdvisor = new SimpleLoggerAdvisor();
        return chatClientBuilder
                .defaultAdvisor(loggerAdvisor)
                .build();
    }

    @Bean
    public RestClient restClient() {
        return new RestClient();
    }

}
