package com.hcl.basicMockito.entity;

public class Student {
    private String name;
    private int id;
    private String email;


    public Student(String name, int roll_no, String email) {
        this.name = name;
        this.id = roll_no;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
