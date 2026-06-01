package com.spring.gemini.service;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class AdvisorServiceImpl implements AdvisorService {

    private ChatClient chatClient;

    public AdvisorServiceImpl(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Value("classpath:/prompts/user_message.st")
    private Resource userMessage;

    @Value("classpath:/prompts/system_message.st")
    private Resource systemMessage;

    public String advisorTemplate(String query) {

        var prompt = chatClient
                .prompt()
                .system(system-> system.text(this.systemMessage))
                .user(user -> user.text(this.userMessage).param("framework", query))
                .call()
                .content();


        return this.chatClient.prompt(prompt).call().content();
    }

    @Override
    public Flux<String> streamChat(String query) {
        return this.chatClient
                .prompt()
                .system(system -> system.text(this.systemMessage))
                .user(user -> user.text(this.userMessage).param("framework", query))
                .stream()
                .content();
    }
}
