package com.example.orderservice;

import com.example.orderservice.model.Order;
import com.example.orderservice.repository.OrderRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;
import java.time.LocalDateTime;
import java.util.Arrays;

@DataMongoTest
public class OrderRepositoryTest {
    @Autowired
    private OrderRepository orderRepository;

    @Test
    public void testCreateAndFindOrder() {
        Order order = new Order();
        order.setCustomerName("Test Customer");
        order.setOrderDate(LocalDateTime.now());
        order.setItems(Arrays.asList("item1", "item2"));
        order.setTotalAmount(100.0);
        Order saved = orderRepository.save(order);
        Assertions.assertNotNull(saved.getId());
        Assertions.assertTrue(orderRepository.findById(saved.getId()).isPresent());
    }
}
