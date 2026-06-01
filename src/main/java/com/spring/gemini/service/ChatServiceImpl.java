package com.spring.gemini.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class ChatServiceImpl implements ChatService {

        private ChatClient chatClient;

        public ChatServiceImpl(ChatClient chatClient) {
            this.chatClient = chatClient;
        }

        @Value("classpath:/prompts/user_message.st")
        private Resource userMessage;

        @Value("classpath:/prompts/system_message.st")
        private Resource systemMessage;

        @Override
        public String chatTemplate(String query,  String userId) {

            return this.chatClient
                    .prompt()
                    .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID, userId))
                    .system(system-> system.text(this.systemMessage))
                    .user(user -> user.text(this.userMessage).param("concept", query))
                    .call()
                    .content();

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

