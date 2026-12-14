package com.jdbcemployee;

class Employee {
    private String ename;
    private int eid;
    private int salary;

    public void setEmpName(String ename) {
        this.ename = ename;
    }

    public String getEmpName() {
        return ename;
    }

    public void setEmpId(int eid) {
        this.eid = eid;
    }

    public int getEmpId() {
        return eid;
    }

    public void setEmpSalary(int salary) {
        this.salary = salary;
    }

    public int getEmpSalary() {
        return salary;
    }
}