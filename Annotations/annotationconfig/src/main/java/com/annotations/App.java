package com.annotations;

import org.springframework.context.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(beansConfiguration.class);
        AnnotationConfigApplicationContext context1 = new AnnotationConfigApplicationContext(beansConfiguration.class,
                springConfiguration.class);

        Student student = context.getBean(Student);
        System.out.print(student);

        Student student1 = context.getBean(Student);
        System.out.print(student1);

        Product product = context1.getBean(Product);
        System.out.print(product);
        Product product1 = context1.getBean(Product);
        System.out.print(product1);
    }
}
