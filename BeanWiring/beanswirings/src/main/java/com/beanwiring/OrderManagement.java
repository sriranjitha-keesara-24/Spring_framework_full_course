package com.beanwiring;

public class OrderManagement {
    private int noOfOrders;
    private double totalAmount;
    private Order order;

    // Default Constructor
    public OrderManagement() {
        System.out.println("OrderManagement Object Created");
    }

    public OrderManagement(int noOfOrders, double totalAmount, Order order) {
        this.noOfOrders = noOfOrders;
        this.totalAmount = totalAmount;
        this.order = order;
    }

    public void setNoOfOrders(int noOfOrders) {
        this.noOfOrders = noOfOrders;
    }

    public int getNoOfOrders() {
        return noOfOrders;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public Order getOrder() {
        return order;
    }

    public String toString() {
        return "No of Orders : " + noOfOrders + "\nTotal Amount  : " + totalAmount + "\nOrders : "
                + order;
    }
}
