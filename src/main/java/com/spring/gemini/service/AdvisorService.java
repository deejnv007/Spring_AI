package com.spring.gemini.service;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

public interface AdvisorService {

    String advisorTemplate(String query);

    Flux<String> streamChat(String query);
}
