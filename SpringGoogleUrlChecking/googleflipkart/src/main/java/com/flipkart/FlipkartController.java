package com.flipkart;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FlipkartController {

    @Autowired
    FlipkartServices flipkartServices;

    @GetMapping("/task/payment/{paymentId}")
    public FlipkartResponse getFlipkartResponse(@PathVariable("paymentId") String id) {
        FlipkartResponse response = flipkartServices.getFlipkartResponse(id);
        return response;
    }
}
