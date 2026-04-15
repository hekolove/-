package org.example.entity;

public class Admin extends User {
    public Admin(String id, String name, String password, String email) {
        super(id, name, password, email, UserRole.ADMIN);
    }
}
