
package com.entity;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();

        context.scan("com.entity");
        context.refresh();

        // Create Entity object
        FlipkartOrder order = new FlipkartOrder();

        order.setProductName("iPhone");
        order.setPrice(100000);

        // Get OrderDbOperation bean
        OrderDbOperation orderdb = context.getBean(OrderDbOperation.class);

        // Save order into database
        orderdb.addOrderRepository(order);

        context.close();
    }
}
