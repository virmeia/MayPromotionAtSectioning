package com.udj.logic;

public class StudentProfileData extends Person { 
    
    private String program;
    private String yearLevel;

    public StudentProfileData(String id, String name, String program, 
                             String department, String college, String year, 
                             String status, String email, String city) {
        super(id, name, department, college, status, email, city);
        this.program = program;
        this.yearLevel = year;
    }
    
    public static StudentProfileData fromArray(String[] data) {
        if (data == null || data.length < 9) {
            throw new IllegalArgumentException("Invalid student data array");
        }
        
        return new StudentProfileData(
            data[0], // id
            data[1], // name
            data[2], // program (Specific)
            data[3], // department
            data[4], // college
            data[5], // year (Specific)
            data[6], // status
            data[7], // email
            data[8]  // city
        );
    }
    
    @Override
    public String getPersonType() {
        return "Student";
    }

    public String getStudentCourse() { return program; }
    public String getStudentYear() { return yearLevel; }
    public String getStudentId() { return super.getId(); }
    public String getStudentName() { return super.getName(); }
    public String getStudentDepartment() { return super.getDepartment(); }
    public String getStudentCollege() { return super.getCollege(); }
    public String getStudentStatus() { return super.getStatus(); }
    public String getStudentEmail() { return super.getEmail(); }
    public String getStudentCity() { return super.getCity(); }
}