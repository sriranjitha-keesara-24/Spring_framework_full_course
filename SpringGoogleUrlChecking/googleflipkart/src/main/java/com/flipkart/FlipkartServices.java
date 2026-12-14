package com.flipkart;

import java.time.LocalDate;
import org.springframework.stereotype.Service;

@Service
public class FlipkartServices {

    public FlipkartResponse getFlipkartResponse(String id) {
        // Return payment details directly (replace with RestTemplate call if an external payment service is running)
        FlipkartResponse response = new FlipkartResponse();
        response.setPaymentId(id);
        response.setPaymentStatus("SUCCESS");
        response.setPaymentDate(LocalDate.now().toString());
        return response;
    }
}
