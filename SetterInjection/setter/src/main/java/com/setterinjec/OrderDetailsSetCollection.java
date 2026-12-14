package com.setterinjec;

import java.util.List;
import java.util.Set;

public class OrderDetailsSetCollection {
    private String orderId;
    private double orderPrice;
    private Set<String> items;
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

    public void setItems(Set<String> items) {
        this.items = items;
    }

    public Set<String> getItems() {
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
        return "Set Collections : OrderDetails [orderId=" + orderId + ", orderPrice=" + orderPrice + ", items=" + items
                + ", noOfOrders=" + noOfOrders + ", isOrdered=" + isOrdered + "]";
    }
}
