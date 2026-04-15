// src/main/java/org/example/entity/User.java
package org.example.entity;

public abstract class User {
    protected String id;
    protected String name;
    protected String password;
    protected String email;
    protected UserRole role;

    public User(String id, String name, String password, String email, UserRole role) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.email = email;
        this.role = role;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public UserRole getRole() { return role; }
    public String getEmail() { return email; }

    public boolean authenticate(String password) {
        return this.password.equals(password);
    }
}



