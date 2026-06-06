package com.spring.gemini.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.document.Document;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.generation.augmentation.ContextualQueryAugmenter;
import org.springframework.ai.rag.preretrieval.query.expansion.MultiQueryExpander;
import org.springframework.ai.rag.preretrieval.query.transformation.RewriteQueryTransformer;
import org.springframework.ai.rag.preretrieval.query.transformation.TranslationQueryTransformer;
import org.springframework.ai.rag.retrieval.join.ConcatenationDocumentJoiner;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChatServiceImpl implements ChatService {

        private Logger logger = LoggerFactory.getLogger(this.getClass());

        private ChatClient chatClient;
        private VectorStore vectorStore;

        public ChatServiceImpl(ChatClient chatClient, VectorStore vectorStore) {
            this.chatClient = chatClient;
            this.vectorStore = vectorStore;
        }


        @Value("classpath:/prompts/user_message.st")
        private Resource userMessage;

        @Value("classpath:/prompts/system_message.st")
        private Resource systemMessage;

//        @Override
//        public String chatTemplate(String query, String userId) {

            //load data from vector database
//            SearchRequest searchRequest = SearchRequest.builder()
//                    .topK(4)
//                    .similarityThreshold(0.8)
//                    .query(query)
//                    .build();
//
//            //similar result user query
//            List<Document> documents = this.vectorStore.similaritySearch(searchRequest);
//            List<String> documentList = documents.stream().map(Document::getText).toList();
//            String contextData = String.join(", ",  documentList);
//
//            logger.info("contextData: {}", contextData);

//            var retrievalAugmentationAdvisor = RetrievalAugmentationAdvisor
//                    .builder()
//                    .documentRetriever(VectorStoreDocumentRetriever
//                            .builder()
//                            .vectorStore(this.vectorStore)
//                            .topK(4)
//                            .similarityThreshold(0.6)
//                    .build())
//                    .queryAugmenter(ContextualQueryAugmenter.builder().allowEmptyContext(true).build())
//                    .build();
//
//            //pass in context
//            return this.chatClient
//                    .prompt()
//                    .advisors(retrievalAugmentationAdvisor)
                    //.advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID, userId))
                    //.system(system-> system.text(this.systemMessage).param("documents", contextData))
                    //.advisors(new QuestionAnswerAdvisor(vectorStore))
//                    .advisors(QuestionAnswerAdvisor
//                            .builder(vectorStore)
//                            .searchRequest(SearchRequest.builder().topK(3).similarityThreshold(0.7)
//                                    .build())
//                            .build())
//                    .user(user -> user.text(this.userMessage).param("query", query))
//                    .call()
//                    .content();
//
//        }

//        @Override
//        public Flux<String> streamChat(String query) {
//            return this.chatClient
//                    .prompt()
//                    .system(system -> system.text(this.systemMessage))
//                    .user(user -> user.text(this.userMessage).param("framework", query))
//                    .stream()
//                    .content();
//        }

    @Override
    public String getResponse(String query) {

        var advisor = RetrievalAugmentationAdvisor.builder()
                .queryTransformers(RewriteQueryTransformer.builder()
                        .chatClientBuilder(chatClient.mutate().clone())
                        .build(),
                        TranslationQueryTransformer.builder().chatClientBuilder(chatClient.mutate().clone()).targetLanguage("Japanese").build()
                )
                .queryExpander(MultiQueryExpander.builder().chatClientBuilder(chatClient.mutate().clone()).numberOfQueries(2).build())
                .documentRetriever(VectorStoreDocumentRetriever.builder()
                        .vectorStore(this.vectorStore)
                        .topK(4)
                        .similarityThreshold(0.69)
                        .build()
                )
                .documentJoiner(new ConcatenationDocumentJoiner())
                .queryAugmenter(ContextualQueryAugmenter.builder().build())
                .build();

        return chatClient
                .prompt()
                .advisors(advisor)
                .user(query)
                .call()
                .content();
    }

    @Override
    public void saveData(List<String> list) {
      // List<Document> documentList = list.stream().map(item -> new Document(item)).collect(Collectors.toList());
       List<Document> documentList = list.stream().map(Document::new).toList();
       this.vectorStore.add(documentList);
    }
}

