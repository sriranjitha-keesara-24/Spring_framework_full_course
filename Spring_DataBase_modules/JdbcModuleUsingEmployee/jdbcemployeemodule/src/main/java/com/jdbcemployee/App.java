
package com.jdbcemployee;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();

        context.scan("com.jdbcemployee");
        context.refresh();

        // Get EmployeeDbOperation bean
        EmployeeDbOperation operation = context.getBean(EmployeeDbOperation.class);

        // Create Employee object
        Employee employee = new Employee();

        // Set employee details
        employee.setEmpName("Ranjitha");
        employee.setEmpId(101);
        employee.setEmpSalary(25000);

        // Insert data into database
        int result = operation.insertVales(employee);

        if (result > 0) {
            System.out.println("Employee data inserted successfully!");
        } else {
            System.out.println("Employee data not inserted!");
        }

        operation.getEmployeeDetails();

        context.close();
    }
}
