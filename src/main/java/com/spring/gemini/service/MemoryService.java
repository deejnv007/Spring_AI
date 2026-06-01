package com.spring.gemini.service;

import reactor.core.publisher.Flux;

public interface MemoryService {
    String chat(String query);
    Flux<String> streamChat(String query);
}
