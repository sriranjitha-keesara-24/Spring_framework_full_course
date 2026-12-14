package com.setterinjec;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        // Either cast or pass the class type directly:
        ProductDetails productDetails = context.getBean("product1", ProductDetails.class);
        System.out.println(productDetails);

        ProductDetails productDetails2 = context.getBean("product2", ProductDetails.class);
        System.out.println(productDetails2);

        OrderDetails orderDetails = context.getBean("order1", OrderDetails.class);
        System.out.println(orderDetails);

        OrderDetailsSetCollection orderDetailsSetcollection = context.getBean("order121",
                OrderDetailsSetCollection.class);
        System.out.println(orderDetailsSetcollection);

        OrderDetailsMapCollection orderDetailsMapcollection = context.getBean("ordermap",
                OrderDetailsMapCollection.class);
        System.out.println(orderDetailsMapcollection);

    }
}
