package com.httpheaders;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    HeaderRepository headerRepository;

    public String getOrders(Orders orders) {
        headerRepository.save(orders);
        return "Order Successful";
    }

}
