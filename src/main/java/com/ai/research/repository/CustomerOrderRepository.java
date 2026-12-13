package com.ai.research.repository;

import com.ai.research.entity.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerOrderRepository extends JpaRepository<CustomerOrder, Long> {

    List<CustomerOrder> findByCustomerEmailIgnoreCase(String customerEmail);

    List<CustomerOrder> findByStatusIgnoreCase(String status);

    List<CustomerOrder> findByProductId(Long productId);
}
