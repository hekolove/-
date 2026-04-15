package org.example.entity;

public class Teacher extends User {
    private String department;

    public Teacher(String id, String name, String password, String email, String department) {
        super(id, name, password, email, UserRole.TEACHER);
        this.department = department;
    }

    public String getDepartment() { return department; }
}
