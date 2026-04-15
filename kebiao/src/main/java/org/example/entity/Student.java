package org.example.entity;

public class Student extends User {
    private String major;
    private String className;

    public Student(String id, String name, String password, String email, String major, String className) {
        super(id, name, password, email, UserRole.STUDENT);
        this.major = major;
        this.className = className;
    }

    public String getMajor() { return major; }
    public String getClassName() { return className; }
}
