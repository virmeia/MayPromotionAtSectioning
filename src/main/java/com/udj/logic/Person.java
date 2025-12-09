package com.udj.logic;

public abstract class Person {
    private String id;
    private String name;
    private String email;
    private String city;
    private String department;
    private String college;
    private String status;

    public Person(String id, String name, String department, String college, String status, String email, String city) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.college = college;
        this.status = status;
        this.email = email;
        this.city = city;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCity() { return city; }
    public String getDepartment() { return department; }
    public String getCollege() { return college; }
    public String getStatus() { return status; }

    public abstract String getPersonType();
}