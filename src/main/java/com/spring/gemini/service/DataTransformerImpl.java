package com.spring.gemini.service;

import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DataTransformerImpl implements DataTransformer {
    @Override
    public List<Document> transform(List<Document> documents) {
        // Implement your transformation logic here
        var splitter = new TokenTextSplitter(300,350,10,5000, true);

        // For example, you can clean the text, extract relevant information, etc.
        return splitter.transform(documents); // Return the transformed documents
    }
}
