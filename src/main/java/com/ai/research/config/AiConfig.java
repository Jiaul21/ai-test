package com.ai.research.config;

import com.ai.research.tools.OrderTools;
import com.ai.research.tools.ProductTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class AiConfig {

    @Bean
    ChatClient chatClient(
            ChatClient.Builder builder,
            ProductTools productTools,
            OrderTools orderTools) {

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
                .defaultTools(
                        productTools,
                        orderTools
                )
                .build();
    }
}
