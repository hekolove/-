package org.example.dao;

import org.example.entity.Course;
import org.example.entity.DayOfWeek;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CourseDAO {
    private Map<String, Course> courses = new HashMap<>();
    private Map<String, List<Course>> studentCourses = new HashMap<>();
    private Map<String, List<Course>> teacherCourses = new HashMap<>();
    private static CourseDAO instance;

    private CourseDAO() {
        initializeTestData();
    }

    public static CourseDAO getInstance() {
        if (instance == null) {
            instance = new CourseDAO();
        }
        return instance;
    }

    private void initializeTestData() {
        Course course1 = new Course("C001", "Java编程", "T001", "A101",
                DayOfWeek.MONDAY, 1, 2, "计算机科学", "CS2023");
        Course course2 = new Course("C002", "数据库原理", "T001", "B201",
                DayOfWeek.WEDNESDAY, 3, 4, "计算机科学", "CS2023");
        Course course3 = new Course("C003", "软件工程", "T001", "A101",
                DayOfWeek.FRIDAY, 1, 2, "软件工程", "SE2023");

        courses.put("C001", course1);
        courses.put("C002", course2);
        courses.put("C003", course3);

        addCourseToStudent("2023001", course1);
        addCourseToStudent("2023001", course2);
        addCourseToStudent("2023002", course3);

        addCourseToTeacher("T001", course1);
        addCourseToTeacher("T001", course2);
        addCourseToTeacher("T001", course3);
    }

    public List<Course> getCoursesByStudentId(String studentId) {
        return studentCourses.getOrDefault(studentId, new ArrayList<>());
    }

    public List<Course> getCoursesByTeacherId(String teacherId) {
        return teacherCourses.getOrDefault(teacherId, new ArrayList<>());
    }

    public List<Course> getAllCourses() {
        return new ArrayList<>(courses.values());
    }

    public Course getCourseById(String courseId) {
        return courses.get(courseId);
    }

    public boolean addCourse(Course course) {
        if (courses.containsKey(course.getCourseId())) {
            return false;
        }
        courses.put(course.getCourseId(), course);
        addCourseToStudent(findStudentIdByClass(course.getClassName()), course);
        addCourseToTeacher(course.getTeacherId(), course);
        return true;
    }

    public boolean updateCourse(Course course) {
        if (!courses.containsKey(course.getCourseId())) {
            return false;
        }
        courses.put(course.getCourseId(), course);
        return true;
    }

    public boolean deleteCourse(String courseId) {
        Course course = courses.remove(courseId);
        if (course != null) {
            removeCourseFromStudent(course);
            removeCourseFromTeacher(course);
            return true;
        }
        return false;
    }

    private void addCourseToStudent(String studentId, Course course) {
        studentCourses.computeIfAbsent(studentId, k -> new ArrayList<>()).add(course);
    }

    private void addCourseToTeacher(String teacherId, Course course) {
        teacherCourses.computeIfAbsent(teacherId, k -> new ArrayList<>()).add(course);
    }

    private void removeCourseFromStudent(Course course) {
        String studentId = findStudentIdByClass(course.getClassName());
        if (studentId != null) {
            List<Course> studentCourseList = studentCourses.get(studentId);
            if (studentCourseList != null) {
                studentCourseList.removeIf(c -> c.getCourseId().equals(course.getCourseId()));
            }
        }
    }

    private void removeCourseFromTeacher(Course course) {
        List<Course> teacherCourseList = teacherCourses.get(course.getTeacherId());
        if (teacherCourseList != null) {
            teacherCourseList.removeIf(c -> c.getCourseId().equals(course.getCourseId()));
        }
    }

    private String findStudentIdByClass(String className) {
        if ("CS2023".equals(className)) return "2023001";
        if ("SE2023".equals(className)) return "2023002";
        return null;
    }
}
