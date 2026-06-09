package com.spring.gemini;

import com.spring.gemini.helper.Helper;
import com.spring.gemini.service.ChatService;
import com.spring.gemini.service.DataLoader;
import com.spring.gemini.service.DataTransformer;
import org.junit.jupiter.api.Test;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringAiWithGeminiApplicationTests {

	@Autowired
	private DataLoader dataLoader;

	@Autowired
	private DataTransformer dataTransformer;

	@Autowired
	private VectorStore  vectorStore;

    @Test
    void testJsonDataLoader(){
         var documents = dataLoader.loadDocumentsFromJson();
		 System.out.println("Documents loaded: " + documents.size());

		 //documents.forEach(System.out::println);
		 documents.forEach(item -> {
			 System.out.println("Document content: " + item);
		 });
	}

	@Test
	void testPdfDataLoader(){
		var documents = dataLoader.loadDocumentsFromPdf();
		System.out.println("Documents loaded: " + documents.size());

		documents.forEach(item -> {
			System.out.println(item);
			System.out.println("-----------------------------");
		});
		System.out.println("Document Read happened now moving to transform...");

		var transformedDocuments = dataTransformer.transform(documents);
		System.out.println("Transformed Documents: " + transformedDocuments.size());

		System.out.println("Now will save data into vector db...");

		this.vectorStore.add(transformedDocuments);
		System.out.println("Saved data into vector db...");
	}

}
