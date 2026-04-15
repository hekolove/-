package org.example.service;

import org.example.dao.CourseDAO;
import org.example.entity.Course;

import java.util.List;

public class CourseService {
    private CourseDAO courseDAO;

    public CourseService() {
        this.courseDAO = CourseDAO.getInstance();
    }

    public List<Course> getStudentTimetable(String studentId) {
        return courseDAO.getCoursesByStudentId(studentId);
    }

    public List<Course> getTeacherTimetable(String teacherId) {
        return courseDAO.getCoursesByTeacherId(teacherId);
    }

    public List<Course> getAllCourses() {
        return courseDAO.getAllCourses();
    }

    public Course getCourseById(String courseId) {
        return courseDAO.getCourseById(courseId);
    }

    public boolean addCourse(Course course) {
        return courseDAO.addCourse(course);
    }

    public boolean updateCourse(Course course) {
        return courseDAO.updateCourse(course);
    }

    public boolean deleteCourse(String courseId) {
        return courseDAO.deleteCourse(courseId);
    }
}
