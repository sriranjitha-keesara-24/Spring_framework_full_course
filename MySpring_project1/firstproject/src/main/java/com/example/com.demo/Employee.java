package com.example.com.demo;

public class Employee {
    private String empName;
    private int empAge;

    // This proporty is refering another class called as address class.
    private Address empAdd;

    // Employee class : Employee class depending on other class Ans: Yes the employee class is dependning on other class which is Address class.

    // collect name, age, address of employee
    // proporties : instance varibale names
    public Employee(String empName, int empAge, Address empAdd) {
        this.empName = empName;
        this.empAge = empAge;
        this.empAdd = empAdd;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpAge(String empAge) {
        this.empAge = empAge;
    }

    public String getEmpAge() {
        return empAge;
    }

    public void setEmpAddress(String empAdd) {
        this.empAdd = empAdd;
    }

    public Address getEmpAddress() {
        return empAdd;
    }
}
