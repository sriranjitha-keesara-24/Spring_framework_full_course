package com.component;

import org.springframework.stereotype.Component;

// Component is singleton by default it will create the some bean object for one bean class

@Component
public class Student {
    private String sName;
    private int sID;
    private String stuCourse;

    public void setStudentName(String sName) {
        this.sName = sName;
    }

    public String getStudentName() {
        return sName;
    }

    public void setStudentId(int sID) {
        this.sID = sID;
    }

    public int getStudentId() {
        return sID;
    }

    public void setStudentCourse(String stuCourse) {
        this.stuCourse = stuCourse;
    }

    public String getStudentCourse() {
        return stuCourse;
    }

}
