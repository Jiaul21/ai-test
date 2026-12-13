package com.ai.research.service;

import java.util.List;
import java.util.Map;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KnowledgeService {

    private final VectorStore vectorStore;

    private final TokenTextSplitter textSplitter =
            TokenTextSplitter.builder()
                    .withChunkSize(500)
                    .withMinChunkSizeChars(100)
                    .build();



    public List<Document> ingestText(String source, String text) {

        // 1. Create a document with source metadata
        Document document = new Document(text, Map.of("source", source));

        // 2. Split the document into chunks
        List<Document> chunks = textSplitter.apply(List.of(document));

        // 3. Generate embeddings and save everything
        vectorStore.add(chunks);

        return chunks;
    }

    public List<Document> search(String question) {

        SearchRequest searchRequest = SearchRequest.builder()
                .query(question)
                .topK(5)
                .build();

        return vectorStore.similaritySearch(searchRequest);
    }
}