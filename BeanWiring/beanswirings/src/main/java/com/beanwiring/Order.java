package com.beanwiring;

public class Order {
    private String orderId;
    private double orderValue;
    private Product product;

    // Default Constructor
    public Order() {
        System.out.println("Order Object Created");
    }

    // Constructor Injection
    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderValue(double orderValue) {
        this.orderValue = orderValue;
    }

    public double getOrderValue() {
        return orderValue;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Product getProduct() {
        return product;
    }

    public String toString() {
        return "Order Id : " + orderId + "\nOrder Value : " + orderValue + "\nProduct : " + product;
    }
}
