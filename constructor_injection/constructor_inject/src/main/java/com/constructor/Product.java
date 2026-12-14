package com.constructor;

// Constructor Class
public class Product {
    // First we need to create the variables to provide a details for the product
    private String productName;
    private String productID;
    private String price;

    // Creating the parameterized constructor
    public Product(String productName, String productID, String price) {
        this.productName = productName;
        this.productID = productID;
        this.price = price;
    }

    // creating the Default Constructor
    public Product() {

    }

    // So If we are not using Constructor injection for the Dependency Injection so
    // we can use the Setter Injection(getter and setter methods) to provide the
    // details for the spring framework.

    public String toString() {
        return "Product Name : " + productName + "\nProduct Id : " + productID + "\nPrice : " + price;
    }
}