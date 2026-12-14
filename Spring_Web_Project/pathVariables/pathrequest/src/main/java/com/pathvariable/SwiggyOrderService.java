
package com.pathvariable;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SwiggyOrderService {

    @Autowired
    OrderSwiggyRepository orderRepository;

    public String createOrderDetails(UserOrderRequest userOrderRequest) {

        SwiggyOrders orders = new SwiggyOrders();

        orders.setOrderId(userOrderRequest.getOrderId());
        orders.setOrderStatus(userOrderRequest.getOrderStatus());
        orders.setAmount(userOrderRequest.getAmount());
        orders.setEmailId(userOrderRequest.getEmailId());

        orderRepository.save(orders);

        return "Order Created Successfully";
    }

    public UserOrderResponse getOrderDetails(String email) {

        SwiggyOrders orders = orderRepository.findByEmailId(email).orElse(null);

        if (orders == null) {
            return null;
        }

        UserOrderResponse response = new UserOrderResponse();

        response.setEmailId(orders.getEmailId());
        response.setOrderId(orders.getOrderId());
        response.setAmount(orders.getAmount());
        response.setOrderStatus(orders.getOrderStatus());

        return response;
    }

    public List<UserOrderResponse> getAllOrderDetails(String email, String orderStatus) {

        List<SwiggyOrders> orders = orderRepository.findByEmailIdAndOrderStatus(email, orderStatus);

        List<UserOrderResponse> responses = new ArrayList<>();

        for (SwiggyOrders order : orders) {

            UserOrderResponse response = new UserOrderResponse();

            response.setEmailId(order.getEmailId());
            response.setOrderId(order.getOrderId());
            response.setAmount(order.getAmount());
            response.setOrderStatus(order.getOrderStatus());

            responses.add(response);
        }

        return responses;
    }
}
