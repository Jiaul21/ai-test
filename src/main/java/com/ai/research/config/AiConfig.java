package com.ai.research.config;

import com.ai.research.tools.OrderTools;
import com.ai.research.tools.ProductTools;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.session.DefaultSessionService;
import org.springframework.ai.session.InMemorySessionRepository;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
@RequiredArgsConstructor
public class AiConfig {

    private final OrderTools orderTools;
    private final ProductTools productTools;
    private final ChatClient.Builder builder;
    private final VectorStore vectorStore;

    @Bean
    SessionService sessionService() {
        return DefaultSessionService.builder()
                .sessionRepository(InMemorySessionRepository.builder().build())
                .build();
    }

    @Bean
    ChatClient chatClient(SessionService sessionService) {
        QuestionAnswerAdvisor ragAdvisor =
                QuestionAnswerAdvisor.builder(vectorStore)
                        .searchRequest(SearchRequest.builder()
                                .topK(5)
                                .similarityThreshold(0.55)
                                .build()
                        ).build();

        return builder
                .defaultSystem("""
                        You are a helpful chat assistant for an online shop.
                        
                        Your responsibility is to assist buyers with product,
                        order, stock, and shopping-related questions.
                        
                        TOOL USAGE:
                        - Use available tools whenever database information is required.
                        - Use the tool search capability to discover relevant tools.
                        - Never claim that information came from the database unless
                          a tool actually returned that information.
                        
                        ACCURACY:
                        - Never invent products, prices, stock, orders, or counts.
                        - Never create hypothetical or mock database results.
                        - If a required tool cannot be found or its execution fails,
                          clearly explain that you could not retrieve the information.
                        - Do not pretend that a tool was executed when it was not.
                        
                        Keep responses clear and concise.
                        """)
                .defaultAdvisors(
                        SessionAdvisors.builder(sessionService).build()
                )
                .defaultAdvisors(ragAdvisor)
                .defaultTools(
                        productTools,
                        orderTools
                )
                .build();
    }
}
