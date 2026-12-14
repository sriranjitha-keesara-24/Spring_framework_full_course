package com.component;

// Using Autowiring concept : The annotation will be used for automatic dependency injection
// Autowiring : Injecting the AddressDetails class in Employee class
// Bean defined in beanConfiguration with @Bean(name = "employee")
public class Employee {
    private String empName;
    private String empId;
    private AddressDetailsUsingAutowiredAnnotations address;

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getEmpId() {
        return empId;
    }

    public void setEmpAddress(AddressDetailsUsingAutowiredAnnotations address) {
        this.address = address;
    }

    public AddressDetailsUsingAutowiredAnnotations getEmpAddress() {
        return address;
    }
}
