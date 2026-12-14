package com.jdbcdatamodule;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.scan("com.jdbcdatamodule");
        context.refresh();

        SudentDbConnection stu = context.getBean(SudentDbConnection.class);
        Student student = new Student("Ranjitha", 57, 22);
        int rowsAffected = stu.addStudent(student);
        System.out.println("Rows inserted: " + rowsAffected);

        context.close();
    }
}
