package org.example.entity;

public class Course {
    private String courseId;
    private String courseName;
    private String teacherId;
    private String classroomId;
    private DayOfWeek dayOfWeek;
    private int startPeriod;
    private int endPeriod;
    private String major;
    private String className;

    public Course(String courseId, String courseName, String teacherId, String classroomId,
                  DayOfWeek dayOfWeek, int startPeriod, int endPeriod, String major, String className) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.teacherId = teacherId;
        this.classroomId = classroomId;
        this.dayOfWeek = dayOfWeek;
        this.startPeriod = startPeriod;
        this.endPeriod = endPeriod;
        this.major = major;
        this.className = className;
    }

    public String getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }
    public String getTeacherId() { return teacherId; }
    public String getClassroomId() { return classroomId; }
    public DayOfWeek getDayOfWeek() { return dayOfWeek; }
    public int getStartPeriod() { return startPeriod; }
    public int getEndPeriod() { return endPeriod; }
    public String getMajor() { return major; }
    public String getClassName() { return className; }

    public void setCourseName(String courseName) { this.courseName = courseName; }
    public void setClassroomId(String classroomId) { this.classroomId = classroomId; }
}
