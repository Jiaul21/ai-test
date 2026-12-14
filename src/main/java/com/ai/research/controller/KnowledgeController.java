package com.ai.research.controller;

import com.ai.research.service.ChunkingStrategy;
import com.ai.research.service.KnowledgeService;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.ai.document.Document;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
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

    @PostMapping(value = "/ingest/file", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public List<Document> ingestFile(@RequestParam("file") MultipartFile file,
                                     @RequestParam(required = false) String source,
                                     @RequestParam(defaultValue = "TOKEN") ChunkingStrategy strategy) throws IOException {

        String filename = file.getOriginalFilename();
        String resolvedSource = (source != null && !source.isBlank())
                ? source
                : (filename != null ? filename : "uploaded-file");

        String text;
        boolean isPdf = "application/pdf".equalsIgnoreCase(file.getContentType())
                || (filename != null && filename.toLowerCase().endsWith(".pdf"));

        if (isPdf) {
            try (PDDocument document = Loader.loadPDF(file.getBytes())) {
                text = new PDFTextStripper().getText(document);
            }
        } else {
            text = new String(file.getBytes(), StandardCharsets.UTF_8);
        }

        return knowledgeService.ingestText(resolvedSource, text, strategy);
    }

    @GetMapping("/search")
    public List<Document> search(@RequestParam String question) {
        return knowledgeService.search(question);
    }
}