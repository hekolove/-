package org.example.dao;

import org.example.entity.Classroom;
import org.example.entity.Course;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ClassroomDAO {
    private Map<String, Classroom> classrooms = new HashMap<>();
    private static ClassroomDAO instance;

    private ClassroomDAO() {
        initializeTestData();
    }

    public static ClassroomDAO getInstance() {
        if (instance == null) {
            instance = new ClassroomDAO();
        }
        return instance;
    }

    private void initializeTestData() {
        classrooms.put("A101", new Classroom("A101", "A楼", 50, "投影仪,电脑"));
        classrooms.put("B201", new Classroom("B201", "B楼", 100, "投影仪,音响"));
        classrooms.put("C301", new Classroom("C301", "C楼", 80, "投影仪,电脑,音响"));
    }

    public List<Classroom> getAllClassrooms() {
        return new ArrayList<>(classrooms.values());
    }

    public Classroom getClassroomById(String classroomId) {
        return classrooms.get(classroomId);
    }

    public boolean addClassroom(Classroom classroom) {
        if (classrooms.containsKey(classroom.getClassroomId())) {
            return false;
        }
        classrooms.put(classroom.getClassroomId(), classroom);
        return true;
    }

    public boolean updateClassroom(Classroom classroom) {
        if (!classrooms.containsKey(classroom.getClassroomId())) {
            return false;
        }
        classrooms.put(classroom.getClassroomId(), classroom);
        return true;
    }

    public boolean deleteClassroom(String classroomId) {
        return classrooms.remove(classroomId) != null;
    }
}
