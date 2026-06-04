package com.spring.gemini;

import com.spring.gemini.helper.Helper;
import com.spring.gemini.service.ChatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringAiWithGeminiApplicationTests {

	@Autowired
	private ChatService chatService;
    @Test
	void saveDataToVectorDatabase(){
		System.out.println("Saving data to vector database...");
        this.chatService.saveData(Helper.getData());
		System.out.println("Saved data to vector database...");
	}

}
