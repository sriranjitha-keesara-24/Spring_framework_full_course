
package com.annotations;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(beansConfiguration.class);

        AnnotationConfigApplicationContext context1 = new AnnotationConfigApplicationContext(
                beansConfiguration.class,
                SpringConfiguration.class);

        Student student = context.getBean(Student.class);
        System.out.println(student);

        Student student1 = context.getBean(Student.class);
        System.out.println(student1);

        Product product = context1.getBean(Product.class);
        System.out.println(product);

        Product product1 = context1.getBean(Product.class);
        System.out.println(product1);

        context.close();
        context1.close();
    }
}
