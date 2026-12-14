package com.setterinjec;

import java.util.List;

public class OrderDetails {
    private String orderId;
    private double orderPrice;
    private List<String> items;
    private int noOfOrders;
    private boolean isOrdered;

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderPrice(double orderPrice) {
        this.orderPrice = orderPrice;
    }

    public double getOrderPrice() {
        return orderPrice;
    }

    public void setItems(List<String> items) {
        this.items = items;
    }

    public List<String> getItems() {
        return items;
    }

    public void setNoOfOrders(int noOfOrders) {
        this.noOfOrders = noOfOrders;
    }

    public int getNoOfOrders() {
        return noOfOrders;
    }

    public void setIsOrdered(boolean isOrdered) {
        this.isOrdered = isOrdered;
    }

    public boolean getIsOrdered() {
        return isOrdered;
    }

    @Override
    public String toString() {
        return "List Collections : OrderDetails [orderId=" + orderId + ", orderPrice=" + orderPrice + ", items=" + items
                + ", noOfOrders=" + noOfOrders + ", isOrdered=" + isOrdered + "]";
    }
}
