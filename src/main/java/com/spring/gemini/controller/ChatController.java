package com.spring.gemini.controller;

import com.spring.gemini.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping
public class ChatController {
    private ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(value="q", required = true) String query,
                                       @RequestHeader("userId") String userId) {
        return ResponseEntity.ok(chatService.chatTemplate(query, userId));
    }

    @GetMapping("/stream-chat")
    public ResponseEntity<Flux<String>> streamChat(@RequestParam(value="q") String query) {
        return ResponseEntity.ok(chatService.streamChat(query));
    }
}
