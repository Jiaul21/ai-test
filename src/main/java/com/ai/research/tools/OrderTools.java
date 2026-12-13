package com.ai.research.tools;

import com.ai.research.entity.CustomerOrder;
import com.ai.research.repository.CustomerOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OrderTools {

    private final CustomerOrderRepository customerOrderRepository;

    @Tool(description = "Find all orders placed by a customer using their email address")
    public List<CustomerOrder> getOrdersByCustomerEmail(
            @ToolParam(description = "Customer email address") String email) {
        return customerOrderRepository.findByCustomerEmailIgnoreCase(email);
    }

    @Tool(description = "Find all orders with a specific status, such as PENDING, SHIPPED, or DELIVERED")
    public List<CustomerOrder> getOrdersByStatus(
            @ToolParam(description = "Order status") String status) {
        return customerOrderRepository.findByStatusIgnoreCase(status);
    }

    @Tool(description = "Find all orders for a specific product by its product ID")
    public List<CustomerOrder> getOrdersByProductId(
            @ToolParam(description = "Product ID") Long productId) {
        return customerOrderRepository.findByProductId(productId);
    }
}
