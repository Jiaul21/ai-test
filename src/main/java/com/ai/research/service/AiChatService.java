package com.ai.research.service;

import com.ai.research.dto.ChatResponse;
import com.ai.research.tools.OrderTools;
import com.ai.research.tools.ProductTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.api.MemoryAdvisor;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AiChatService {

    private final ChatClient chatClient;

    public AiChatService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public ChatResponse chat(String question, String conversationId) {

        String newConversationId= conversationId != null ? conversationId : UUID.randomUUID().toString();

        return new ChatResponse(chatClient.prompt()
                .user(question)
                .advisors(
                        SessionAdvisors.session(newConversationId)
                )
                .call()
                .content(),newConversationId);
    }
}