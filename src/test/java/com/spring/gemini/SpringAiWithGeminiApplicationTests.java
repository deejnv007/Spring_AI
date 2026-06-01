package com.spring.gemini;

import com.spring.gemini.service.ChatService;
import lombok.experimental.Accessors;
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
      var res =  this.chatService.chatTemplate();
		System.out.println(res);
	}

}
