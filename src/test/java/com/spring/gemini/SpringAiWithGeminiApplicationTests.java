package com.spring.gemini;

import com.spring.gemini.service.ChatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringAiWithGeminiApplicationTests {

	@Test
	void contextLoads() {
	}

	@Autowired
    private ChatService chatService;
	@Test
	void testTemplateRender(){
      var res =  this.chatService.chatTemplate("What is the capital of France?", "abc123");
		System.out.println(res);
	}

}
