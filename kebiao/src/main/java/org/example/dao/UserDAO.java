// src/main/java/org/example/dao/UserDAO.java
package org.example.dao;

import org.example.entity.*;

import java.util.*;

public class UserDAO {
    private Map<String, User> users = new HashMap<>();
    private static UserDAO instance;

    private UserDAO() {
        initializeTestData();
    }

    public static UserDAO getInstance() {
        if (instance == null) {
            instance = new UserDAO();
        }
        return instance;
    }

    private void initializeTestData() {
        users.put("2023001", new Student("2023001", "张三", "123456", "zhangsan@edu.com", "计算机科学", "CS2023"));
        users.put("2023002", new Student("2023002", "李四", "123456", "lisi@edu.com", "软件工程", "SE2023"));
        users.put("T001", new Teacher("T001", "王教授", "123456", "wang@edu.com", "计算机学院"));
        users.put("A001", new Admin("A001", "管理员", "admin123", "admin@edu.com"));
    }

    public User getUserById(String id) {
        return users.get(id);
    }

    public boolean addUser(User user) {
        if (users.containsKey(user.getId())) {
            return false;
        }
        users.put(user.getId(), user);
        return true;
    }

    public boolean validateUser(String id, String password) {
        User user = users.get(id);
        return user != null && user.authenticate(password);
    }
}