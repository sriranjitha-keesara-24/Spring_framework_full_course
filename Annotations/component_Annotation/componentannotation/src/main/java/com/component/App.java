// package com.component;

// import org.springframework.context.annotation.AnnotationConfigApplicationContext;

// /**
//  * Hello world!
//  *
//  */
// public class App {
//     public static void main(String[] args) {
//         AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
//         context.scan("com.component");
//         context.refresh();
//         Student student = context.getBean(Student.class);
//         System.out.println(student);
//         Student student1 = context.getBean(Student.class);
//         System.out.println(student1);
//         Product product = context.getBean(Product.class);
//         System.out.println(product);
//         Product product1 = context.getBean(Product.class);
//         System.out.println(product1);
//         AnnotationConfigApplicationContext context1 = new AnnotationConfigApplicationContext("beanConfiguration");
//         Employee emp1 = context1.getBean("employee", Employee.class);
//         System.out.println(emp1);
//     }
// }

package com.component;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();

        context.scan("com.component");
        context.refresh();

        Student student = context.getBean(Student.class);
        System.out.println(student);

        Student student1 = context.getBean(Student.class);
        System.out.println(student1);

        Product product = context.getBean(Product.class);
        System.out.println(product);

        Product product1 = context.getBean(Product.class);
        System.out.println(product1);

        Employee emp1 = context.getBean("employee", Employee.class);
        System.out.println(emp1.getEmpName());
        System.out.println(emp1.getEmpId());
        System.out.println(emp1.getEmpAddress());

        context.close();
    }
}