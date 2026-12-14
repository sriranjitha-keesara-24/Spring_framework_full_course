package com.beans;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("bean.xml");
        ProductDetails productdetails = context.getBean("product", ProductDetails.class);
        System.out.print(productdetails.getproductDetails());
    }
}
