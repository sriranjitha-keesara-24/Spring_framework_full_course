package com.httpheaders;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    OrderService orderService;

    @GetMapping("/get")
    public String getOrders(
            @RequestHeader(value = "security-token", required = false, defaultValue = "ghxsabx") String token_value,
            @RequestParam("location") String location) {
        return "This is Flipkart application with token : " + token_value + " Location : " + location;
    }
}

// When we doesnot keep the (security-token : tokenvalue) we get the 400 Bad
// Request error..
// Error is security-token header in the postman we get an error like this
