package com.jdbcdatamodule;

public class Student {
    private String stuname;
    private int id;
    private int age;

    public Student(String stuname, int id, int age) {
        this.stuname = stuname;
        this.id = id;
        this.age = age;
    }

    public void setStudentName(String stuname) {
        this.stuname = stuname;
    }

    public String getStudentName() {
        return stuname;
    }

    public void setStudentId(int id) {
        this.id = id;
    }

    public int getStudentId() {
        return id;
    }

    public void setStudentAge(int age) {
        this.age = age;
    }

    public int getStudentAge() {
        return age;
    }

}
