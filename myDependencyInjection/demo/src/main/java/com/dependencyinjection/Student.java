package com.dependencyinjection;

public class Student {
    private String studentName;
    private int age;
    private int rollno;

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    @Override
    public String toString() {
        return "Student [studentName=" + studentName + ", age=" + age + ", rollno=" + rollno + "]";
    }
}
