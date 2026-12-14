package com.component;

// Bean defined in beanConfiguration with @Bean
public class AddressDetailsUsingAutowiredAnnotations {
    private String streetName;
    private int streetNo;
    private String city;
    private String state;
    private String pinCode;

    public void setStreetName(String streetsName) {
        this.streetName = streetsName;
    }

    public String getStreetName() {
        return streetName;
    }

    public void setStreetNo(int streetNo) {
        this.streetNo = streetNo;
    }

    public int getStreetNo() {
        return streetNo;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getState() {
        return state;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }

    public String getPinCode() {
        return pinCode;
    }

    @Override
    public String toString() {
        return "Address Details : [streetNo=" + streetNo + ", streetName=" + streetName
                + ", city=" + city + ", state=" + state + ", pinCode=" + pinCode + "]";
    }
}
