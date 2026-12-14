package com.springautowiring;

public class Order {
    private int noOfOrders;
    private Product product;

    public void setNoOfOrders(int noOfOrders) {
        this.noOfOrders = noOfOrders;
    }

    public int getNoOfOrders() {
        return noOfOrders;
    }

    // Inject the Product class into Orders
    public void setProduct(Product product) {
        this.product = product;
    }

    public Product getProduct() {
        return product;
    }
}
