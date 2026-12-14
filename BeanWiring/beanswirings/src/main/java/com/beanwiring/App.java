package com.beanwiring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {

        // Create Spring Container
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        // Get OrderManagement Bean
        OrderManagement orderManagement = context.getBean("orderManagement", OrderManagement.class);

        // Display Order Management Details
        System.out.println("\n========== ORDER MANAGEMENT ==========");

        System.out.println("Number of Orders: " +
                orderManagement.getNoOfOrders());

        System.out.println("Total Amount: " +
                orderManagement.getTotalAmount());

        // Get Order Object
        Order order = orderManagement.getOrder();

        System.out.println("\n========== ORDER DETAILS ==========");

        System.out.println("Order ID: " + order.getOrderId());

        System.out.println("Order Value: " + order.getOrderValue());

        // Get Product Object
        Product product = order.getProduct();

        System.out.println("\n========== PRODUCT DETAILS ==========");

        System.out.println("Product ID: " + product.getProductId());

        System.out.println("Product Name: " + product.getProductName());

        // Close Spring Container
        context.close();
    }
}