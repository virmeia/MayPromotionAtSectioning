package com.udj.logic;

public class TeacherProfileData extends Person { 

    public TeacherProfileData(String id, String name, String department, String college, 
                              String status, String email, String city) {
        super(id, name, department, college, status, email, city);
    }
    
    public static TeacherProfileData fromArray(String[] data) {
        if (data == null || data.length < 7) {
            throw new IllegalArgumentException("Invalid teacher data array");
        }
        
        return new TeacherProfileData(
            data[0], // id
            data[1], // name
            data[2], // department
            data[3], // college
            data[4], // status
            data[5], // email
            data[6]  // city
        );
    }

    @Override
    public String getPersonType() {
        return "Teacher";
    }
    
    public String getTeacherID() { return super.getId(); }
    public String getTeacherName() { return super.getName(); }
    public String getTeacherDepartment() { return super.getDepartment(); }
    public String getTeacherCollege() { return super.getCollege(); }
    public String getTeacherStatus() { return super.getStatus(); }
    public String getTeacherEmail() { return super.getEmail(); }
    public String getTeacherCity() { return super.getCity(); }
}