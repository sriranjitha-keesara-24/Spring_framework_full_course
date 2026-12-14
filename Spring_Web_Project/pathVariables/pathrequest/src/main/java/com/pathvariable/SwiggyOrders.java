package com.pathvariable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "swiggyOrders")
public class SwiggyOrders {

    @Id
    @Column(name = "orderId")
    private int orderId;
    @Column(name = "orderStatus")
    private String orderStatus;
    @Column(name = "amount")
    private double amount;
    @Column(name = "emailId")
    private String emailId;

    public SwiggyOrders() {

    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getEmailId() {
        return emailId;
    }

}
