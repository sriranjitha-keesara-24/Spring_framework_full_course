package com.beanwiring;

public class Product {
    private String productId;
    private String productName;

    // Constructor Injection
    public Product(String productId, String productName) {
        this.productId = productId;
        this.productName = productName;
    }

    // Setter Injection
    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }

    public String toString() {
        return "Product Id : " + productId + "\nProduct name : " + productName;
    }
}
