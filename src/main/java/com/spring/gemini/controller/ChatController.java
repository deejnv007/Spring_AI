package com.spring.gemini.controller;

import com.spring.gemini.entity.Tutorial;
import com.spring.gemini.service.ChatService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
public class ChatController {

//    private ChatClient chatClient;
//
//    public ChatController(ChatClient.Builder builder) {
//        this.chatClient = builder.build();
//    }

//    public ChatController(ChatModel chatModel){
//        System.out.println(chatModel.getClass().getName());
//        this.chatClient = ChatClient.builder(chatModel).build();
//    }

//    private ChatClient grokChatClient;
//    private ChatClient openrouterChatClient;

//    public ChatController(OpenAiChatModel grokChatModel, OpenAiChatModel openrouterChatModel) {
//        this.grokChatClient = ChatClient.builder(grokChatModel).build();
//        this.openrouterChatClient = ChatClient.builder(openrouterChatModel).build();
//     }

//    public ChatController(@Qualifier("grokChatClient") ChatClient grokChatClient, @Qualifier("openrouterChatClient") ChatClient openrouterChatClient) {
//        this.grokChatClient = grokChatClient;
//        this.openrouterChatClient = openrouterChatClient;
//    }
    private ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(value="q") String query) {
        //String responseContent = this.grokChatClient.prompt(query).call().content();
//        var responseContent = this.chatClient.prompt(query).call().content();
//
//        return ResponseEntity.ok(responseContent);

          return ResponseEntity.ok(chatService.chat(query));
    }

}
