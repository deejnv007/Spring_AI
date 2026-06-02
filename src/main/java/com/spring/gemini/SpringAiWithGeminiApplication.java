package com.spring.gemini;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringAiWithGeminiApplication {
//	@Value("${Spring_AI_With_Grok}")
//	private String apiKey;
//
//	@PostConstruct
//	public void checkKey() {
//		System.out.println("API KEY LOADED: " + apiKey);
//	}

//	@Value("${Spring_AI_With_OpenRouter}")
//	private String apiKey2;
//
//	@PostConstruct
//	public void checkKey2() {
//		System.out.println("API KEY LOADED: " + apiKey2);
//	}

	public static void main(String[] args) {
		SpringApplication.run(SpringAiWithGeminiApplication.class, args);
	}

}
