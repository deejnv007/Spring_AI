package com.spring.gemini.controller;

import com.spring.gemini.service.AdvisorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/advisor")
public class AdvisorController {

    private AdvisorService advisorService;

    public AdvisorController(AdvisorService advisorService) {
        this.advisorService = advisorService;
    }

    @GetMapping("/chat")
    public String advisorTemplate(@RequestParam(value = "q") String query) {
      return advisorService.advisorTemplate(query);
    }

    @GetMapping("/stream-chat")
    public ResponseEntity<Flux<String>> streamChat(@RequestParam(value = "q")  String query) {
        return ResponseEntity.ok(advisorService.streamChat(query));
    }
}
