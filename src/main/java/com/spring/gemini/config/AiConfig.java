package com.spring.gemini.config;

import com.spring.gemini.advisors.TokenPrintAdvisor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.memory.repository.jdbc.JdbcChatMemoryRepository;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AiConfig {

      @Bean
      public ChatMemory chatMemory(JdbcChatMemoryRepository jdbcChatMemoryRepository) {
          return MessageWindowChatMemory.builder()
                  .chatMemoryRepository(jdbcChatMemoryRepository)
                  .maxMessages(12)
                  .build();
      }

       private Logger logger = LoggerFactory.getLogger(AiConfig.class);
       @Bean
       public ChatClient chatClient(ChatClient.Builder builder, ChatMemory chatMemory) {
           this.logger.info("ChatMemoryImpl class" + chatMemory.getClass().getName());

           MessageChatMemoryAdvisor messageChatMemoryAdvisor = MessageChatMemoryAdvisor.builder(chatMemory).build();

          return builder
                  .defaultAdvisors(messageChatMemoryAdvisor, new SimpleLoggerAdvisor(), new SafeGuardAdvisor(List.of("religion", "politics")))
                  .defaultSystem("You are an assistant, answer accordingly.")
                  .defaultOptions(OpenAiChatOptions.builder()
                  .model("llama-3.1-8b-instant")
                  .temperature(0.3)
                  .maxTokens(300)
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
