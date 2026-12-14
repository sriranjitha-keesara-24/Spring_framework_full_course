package com.entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class OrderDbOperation {
    @Autowired
    FlipkartOrderRepository flipkartOrderRepository;

    @Transactional
    public void addOrderRepository(FlipkartOrder order) {
        flipkartOrderRepository.save(order);
        System.out.println("Order Saved Successfully!");
    }

}
