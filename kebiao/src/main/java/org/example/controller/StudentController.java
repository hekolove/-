// src/main/java/org/example/controller/StudentController.java
package org.example.controller;

import org.example.entity.Course;
import org.example.entity.DayOfWeek;
import org.example.entity.User;
import org.example.service.CourseService;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;



public class StudentController {
    private CourseService courseService;
    private User currentUser;

    public StudentController(User currentUser) {
        this.courseService = new CourseService();
        this.currentUser = currentUser;
    }

    public void viewTimetable() {
        List<Course> courses = courseService.getStudentTimetable(currentUser.getId());
        displayTimetable(courses, "学生课表 - " + currentUser.getName());
    }

    public void viewDailyTimetable(DayOfWeek day) {
        List<Course> allCourses = courseService.getStudentTimetable(currentUser.getId());
        List<Course> dailyCourses = allCourses.stream()
                .filter(course -> course.getDayOfWeek() == day)
                .collect(Collectors.toList());
        displayTimetable(dailyCourses, day + "的课程安排 - " + currentUser.getName());
    }

    private void displayTimetable(List<Course> courses, String title) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println(title);
        System.out.println("=".repeat(50));

        if (courses.isEmpty()) {
            System.out.println("暂无课程安排");
            return;
        }

        Map<DayOfWeek, List<Course>> coursesByDay = courses.stream()
                .collect(Collectors.groupingBy(Course::getDayOfWeek));

        for (DayOfWeek day : DayOfWeek.values()) {
            List<Course> dayCourses = coursesByDay.get(day);
            if (dayCourses != null && !dayCourses.isEmpty()) {
                System.out.println("\n" + day + ":");
                for (Course course : dayCourses) {
                    System.out.printf("  第%d-%d节: %s (教室: %s)%n",
                            course.getStartPeriod(), course.getEndPeriod(),
                            course.getCourseName(), course.getClassroomId());
                }
            }
        }
        System.out.println("=".repeat(50));
    }

    public List<Course> getStudentTimetable(String studentId) {
        //String studentId = "";
        return courseService.getStudentTimetable(studentId);
    }
}
