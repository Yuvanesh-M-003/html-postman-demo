package com.example.StudentDetailsAPI;

public class StudentModel {
    private String name;
    private String dept;

    public StudentModel(){}

    public StudentModel(String name , String dept)
    {
        this.name = name;
        this.dept = dept;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
