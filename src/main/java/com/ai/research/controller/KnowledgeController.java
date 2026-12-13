package com.ai.research.controller;

import com.ai.research.service.ChunkingStrategy;
import com.ai.research.service.KnowledgeService;
import org.springframework.ai.document.Document;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/knowledge")
public class KnowledgeController {

    private final KnowledgeService knowledgeService;

    public KnowledgeController(KnowledgeService knowledgeService) {
        this.knowledgeService = knowledgeService;
    }

    @PostMapping("/ingest")
    public List<Document> ingest(@RequestParam String source,
                                 @RequestParam(defaultValue = "TOKEN") ChunkingStrategy strategy,
                                 @RequestBody String text) {

        return knowledgeService.ingestText(source, text, strategy);
    }

    @GetMapping("/search")
    public List<Document> search(@RequestParam String question) {
        return knowledgeService.search(question);
    }
}