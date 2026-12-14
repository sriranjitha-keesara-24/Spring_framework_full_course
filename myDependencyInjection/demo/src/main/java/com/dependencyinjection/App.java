
package com.dependencyinjection;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {

        // Load Spring XML configuration
        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("beans.xml")) {

            // Get Student bean
            Student student = context.getBean("student", Student.class);

            System.out.println("----- Student Details -----");
            System.out.println("Student Name: " + student.getStudentName());
            System.out.println("Student Age: " + student.getAge());
            System.out.println("Roll Number: " + student.getRollno());

            // Get Colleges bean
            Colleges colleges = context.getBean("colleges", Colleges.class);

            System.out.println("\n----- College Details -----");
            System.out.println("Faculty: " + colleges.getFaculty());
            System.out.println("Department: " + colleges.getDepartment());

            // Get injected Student object
            System.out.println("Student Details: "
                    + colleges.getStudentDetails());
        }
    }
}
