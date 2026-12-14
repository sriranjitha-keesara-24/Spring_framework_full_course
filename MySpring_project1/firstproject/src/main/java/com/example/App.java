package com.example;

import com.example.com.demo.Address;
import com.example.com.demo.Employee;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        Address add = new Address("Telangana", "Khammam", "507209");
        add.setState();
        add.setCity();
        add.setPincode();
        System.out.print(add.getState());
        System.out.print(add.getCity());
        System.out.print(add.getPincode());

        Employee emp = new Employee("Ranjitha", 21, add);
    }
}
