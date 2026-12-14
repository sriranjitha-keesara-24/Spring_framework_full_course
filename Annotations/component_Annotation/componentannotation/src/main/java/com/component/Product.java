package com.component;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

// Scope Objects creation : scope means visibility and lifecycle of bean objects

// Prototype wll create a new object for every bean object request
@Scope("prototype")
@Component
public class Product {
    private String productName;
    private int productID;
    private double price;

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductId(int productId) {
        this.productID = productId;
    }

    public int getProductId() {
        return productID;
    }

    public void setProductPrice(double price) {
        this.price = price;
    }

    public double getProductPrice() {
        return price;
    }
}
