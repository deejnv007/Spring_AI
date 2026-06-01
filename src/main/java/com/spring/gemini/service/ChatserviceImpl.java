package com.spring.gemini.service;

import com.spring.gemini.entity.Tutorial;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ChatserviceImpl implements ChatService{

    private ChatClient chatClient;

    public ChatserviceImpl(ChatClient chatClient) {
        this.chatClient = chatClient;

    }

    @Value("classpath:/prompts/user_message.st")
    private Resource userMessage;

    @Value("classpath:/prompts/system_message.st")
    private Resource systemMessage;

    @Override
    public String chat(String query) {
        String prompt = "Why Rohit Sharma is known as Hitman?";
//        String responseContent = chatClient
//                .prompt()
//                .user(prompt)
//                .system("Answer the question in 50 words")
//                .call()
//                .content();

//        Prompt prompt1 =  new Prompt(query);
//        List<Tutorial> tut = chatClient
//                .prompt(prompt1)
//                .call()
//                .entity(new ParameterizedTypeReference<List<Tutorial>>(){
//                });

//        System.out.println(metadata);


//        Prompt prompt1 =  new Prompt(query, OpenAiChatOptions.builder()
//                .model("gpt-3.5-turbo")
//                .temperature(0.5)
//                .maxTokens(500)
//                .build());

        Prompt prompt1 = new Prompt(prompt);
        String queryStr = "You are a expert in coding and problem solving. Always write code in JAVA : {query}";
        var tut = chatClient
                .prompt()
                .user(x -> x.text(queryStr).param("query", query))
                .call()
                .content();


        return tut;


    }

    @Override
    public String chatTemplate(){
//        PromptTemplate strTemplate = PromptTemplate.builder()
//                .template("What is the capital of {country} and who is the {PM} husband?").build();
//
//        String renderedMessage = strTemplate.render(Map.of("country", "Italy", "PM", "Georgia Meloni"));
//
//        Prompt prompt = new Prompt(renderedMessage);

//        var systemPromptTemplate = SystemPromptTemplate.builder().template("you are a journalist, Act as a top journalist reputed world wide").build();
//        var systemMessage = systemPromptTemplate.createMessage();
//
//        var userPromptTemplate = PromptTemplate.builder().template("What is the capital of {country} and when did {PM} got married?").build();
//        var userMessage = userPromptTemplate.createMessage(Map.of
//                ("country", "Italy",
//                        "PM", "Georgia Meloni"
//                ));
//        Prompt prompt = new Prompt(systemMessage, userMessage);

//        var prompt = chatClient
//                .prompt()
//                .system(x -> x.text("you are a journalist, Act as a top journalist reputed world wide"))
//                .user(y->y.text("What is the capital of {country} and when did {PM} got married?")
//                        .param("country", "USA")
//                        .param("PM", "Donald Trump"))
//                .call()
//                .content();

        var prompt = chatClient

                .prompt()
                .system(system-> system.text(this.systemMessage))
                .user(user -> user.text(this.userMessage).param("framework", "Spring Boot"))
                .call()
                .content();


        return this.chatClient.prompt(prompt).call().content();

    }
}
