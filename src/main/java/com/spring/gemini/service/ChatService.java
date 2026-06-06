package com.spring.gemini.service;

import reactor.core.publisher.Flux;

import java.util.List;

public interface ChatService {
    String getResponse(String query);
    void saveData(List<String> list);
}
