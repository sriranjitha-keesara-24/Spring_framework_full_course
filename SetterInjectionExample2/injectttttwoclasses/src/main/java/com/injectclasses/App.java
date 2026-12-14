package com.injectclasses;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        // Creating the Student class object
        Student stud1 = context.getBean("student", Student.class);
        System.out.println(stud1);
    }
}
