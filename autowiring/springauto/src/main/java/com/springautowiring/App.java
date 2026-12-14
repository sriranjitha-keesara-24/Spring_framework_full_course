package com.springautowiring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        Order order = context.getBean("order", Order.class);

        System.out.println("Order Details:");
        System.out.println("Number of Orders: " + order.getNoOfOrders());

        Product product = order.getProduct();

        System.out.println("Product Name: " + product.getProductName());
        System.out.println("Product Price: " + product.getPrice());

    }
}