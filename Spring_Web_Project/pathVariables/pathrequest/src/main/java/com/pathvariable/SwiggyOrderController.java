package com.pathvariable;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class SwiggyOrderController {

    @Autowired
    SwiggyOrderService swiggyService;

    @PostMapping(path = "/userOrder")
    public String createOrderDetails(@RequestBody UserOrderRequest request) {
        String response = swiggyService.createOrderDetails(request);
        return response;
    }

    @GetMapping(path = "/getOrders")
    public UserOrderResponse getOrderDetails(@RequestParam("email") String email) {
        return swiggyService.getOrderDetails(email);

    }

    @GetMapping("/email/{emailId}/status/{status}")
    public List<UserOrderResponse> getAllOrderDetails(
            @PathVariable("emailId") String email,
            @PathVariable("status") String orderStatus) {

        return swiggyService.getAllOrderDetails(email, orderStatus);
    }
}
