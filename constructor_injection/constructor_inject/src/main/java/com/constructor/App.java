package com.constructor;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.ApplicationContext;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("constructorbean.xml");
        Product product1 = context.getBean("product", Product.class);
        System.out.print(product1);

    }
}
