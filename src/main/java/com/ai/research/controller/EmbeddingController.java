package com.ai.research.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/embedding")
public class EmbeddingController {

    private final EmbeddingModel embeddingModel;

    @GetMapping
    public Map<String, Object> embed(@RequestParam String text) {

        float[] vector = embeddingModel.embed(text);

        return Map.of(
                "dimensions", vector.length,
                "embedding", vector
        );
    }

}