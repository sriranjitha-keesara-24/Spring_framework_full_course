package com.injectclasses;

// First we create the Address class because we need to inject the Address class into the Student class
public class Address {
    private String village;
    private String city;
    private String state;
    private String country;
    private int pinCode;

    // Create the Setter and Getter methods
    // Also this are Setter Injection
    public void setVillage(String village) {
        this.village = village;
    }

    public String getVillage() {
        return village;
    }

    // City
    public void setCity(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }

    // State
    public void setState(String state) {
        this.state = state;
    }

    public String getState() {
        return state;
    }

    // Country
    public void setCountry(String country) {
        this.country = country;
    }

    public String getCountry() {
        return country;
    }

    // Pin Code
    public void setPinCode(int pinCode) {
        this.pinCode = pinCode;
    }

    public int getPinCode() {
        return pinCode;
    }

    @Override
    public String toString() {
        return "Address [village=" + village + ", city=" + city + ", state=" + state + ", country=" + country
                + ", pinCode=" + pinCode + "]";
    }
}
