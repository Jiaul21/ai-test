package com.ai.research.controller;

import com.ai.research.dto.ChatRequest;
import com.ai.research.service.AiChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final AiChatService aiChatService;

    public ChatController(AiChatService aiChatService) {
        this.aiChatService = aiChatService;
    }

    @PostMapping
    public ResponseEntity<?> chat(@RequestBody ChatRequest request, @RequestParam(required = false) String conversationId) {
        return ResponseEntity.ok(aiChatService.chat(request.question(),conversationId));
    }
}