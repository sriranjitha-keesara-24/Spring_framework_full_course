package com.example.com.demo;

// Pojo classes
public class Address {
    private String state;
    private String city;
    private String pincode;

    // Address : Is Address class Depends on any other class?? Ans: No it is not depending on any other class.
    public Address(String state, String city, String pincode) {
        this.state = state;
        this.city = city;
        this.pincode = pincode;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getState() {
        return state;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getPincode() {
        return pincode;
    }

}