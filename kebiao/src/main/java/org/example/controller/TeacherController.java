package org.example.controller;

import org.example.entity.Course;
import org.example.entity.DayOfWeek;
import org.example.entity.User;
import org.example.service.CourseService;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TeacherController {
    private CourseService courseService;
    private User currentUser;

    public TeacherController(User currentUser) {
        this.courseService = new CourseService();
        this.currentUser = currentUser;
    }

    public void viewTeachingSchedule() {
        List<Course> courses = courseService.getTeacherTimetable(currentUser.getId());
        displayTimetable(courses, "授课安排 - " + currentUser.getName());
    }

    public boolean updateCourseInfo(String courseId, String newCourseName, String newClassroom) {
        Course existingCourse = courseService.getCourseById(courseId);
        if (existingCourse != null && existingCourse.getTeacherId().equals(currentUser.getId())) {
            existingCourse.setCourseName(newCourseName);
            existingCourse.setClassroomId(newClassroom);
            return courseService.updateCourse(existingCourse);
        }
        return false;
    }

    private void displayTimetable(List<Course> courses, String title) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println(title);
        System.out.println("=".repeat(50));

        if (courses.isEmpty()) {
            System.out.println("暂无授课安排");
            return;
        }

        Map<DayOfWeek, List<Course>> coursesByDay = courses.stream()
                .collect(Collectors.groupingBy(Course::getDayOfWeek));

        for (DayOfWeek day : DayOfWeek.values()) {
            List<Course> dayCourses = coursesByDay.get(day);
            if (dayCourses != null && !dayCourses.isEmpty()) {
                System.out.println("\n" + day + ":");
                for (Course course : dayCourses) {
                    System.out.printf("  第%d-%d节: %s (教室: %s, 班级: %s)%n",
                            course.getStartPeriod(), course.getEndPeriod(),
                            course.getCourseName(), course.getClassroomId(), course.getClassName());
                }
            }
        }
        System.out.println("=".repeat(50));
    }

    public List<Course> getTeacherTimetable(String teacherId) {
        return courseService.getTeacherTimetable(teacherId);
    }
}
