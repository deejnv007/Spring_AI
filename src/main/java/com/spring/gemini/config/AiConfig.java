package com.spring.gemini.config;

import com.mysql.cj.protocol.Message;
import com.spring.gemini.advisors.TokenPrintAdvisor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.document.MetadataMode;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.openai.OpenAiEmbeddingModel;
import org.springframework.ai.openai.OpenAiEmbeddingOptions;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.util.List;

@Configuration
public class AiConfig {

    private static final Logger logger = LoggerFactory.getLogger(AiConfig.class);

//    @Bean
//    public ChatMemory chatMemory(JdbcChatMemoryRepository jdbcChatMemoryRepository) {
//        return MessageWindowChatMemory.builder()
//                .chatMemoryRepository(jdbcChatMemoryRepository)
//                .maxMessages(12)
//                .build();
//    }

    @Bean
    public ChatMemory chatMemory(){
        InMemoryChatMemoryRepository inMemoryChatMemoryRepository = new InMemoryChatMemoryRepository();
        return MessageWindowChatMemory.builder()
                .maxMessages(10)
                .chatMemoryRepository(inMemoryChatMemoryRepository)
                .build();
    }

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder, ChatMemory chatMemory) {
        logger.info("ChatMemoryImpl class: {}", chatMemory.getClass().getName());

        MessageChatMemoryAdvisor messageChatMemoryAdvisor = MessageChatMemoryAdvisor
                .builder(chatMemory)
                .build();

        return builder
                .defaultAdvisors(
                        messageChatMemoryAdvisor,
                        new SimpleLoggerAdvisor(),
                        new SafeGuardAdvisor(List.of("religion", "politics"))
                )
                //.defaultSystem("You are an assistant, answer accordingly.")
                .defaultOptions(OpenAiChatOptions.builder()
                        .model("meta-llama/llama-3.3-70b-instruct")  // ✅ OpenRouter model
                        .temperature(0.4)
                        .maxTokens(400)
                        .build())
                .build();
    }

//      return builder
//                   .defaultAdvisors(new TokenPrintAdvisor(), new SafeGuardAdvisor(List.of("religion", "politics")))
//                   //.defaultSystem("You are an assistant, answer accordingly.")
//                   .defaultOptions(OpenAiChatOptions.builder()
//                           .model("deepseek-r1-distill-8b")
//                           .temperature(0.3)
//                           .maxTokens(300)
//                           .build())
//                   .build();
//       }

//      @Bean(name="grokChatClient")
//      public ChatClient grokChatClient(OpenAiChatModel grokChatModel){
//         return ChatClient.builder(grokChatModel).build();
//      }
//
//      @Bean(name="openrouterChatClient")
//      public ChatClient openrouterChatClient(OpenAiChatModel openrouterChatModel){
//         return ChatClient.builder(openrouterChatModel).build();
//      }
}