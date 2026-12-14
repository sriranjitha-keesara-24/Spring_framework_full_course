package com.injectclasses;

public class Student {
    private String studentName;
    private String studentId;
    private int studentAge;
    private Address address;

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentAge(int studentAge) {
        this.studentAge = studentAge;
    }

    public int getStudentAge() {
        return studentAge;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public Address getAddress() {
        return address;
    }

    public void setStudentAddress(Address address) {
        this.address = address;
    }

    public Address getStudentAddress() {
        return address;
    }

    @Override
    public String toString() {
        return "Student Details [Student Name: " + studentName + ", Student Id: " + studentId + ", Student Age: "
                + studentAge + ", Address: " + address + "]";
    }
}
