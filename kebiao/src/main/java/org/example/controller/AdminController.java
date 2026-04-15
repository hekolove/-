package org.example.controller;

import org.example.entity.Classroom;
import org.example.entity.Course;
import org.example.entity.DayOfWeek;
import org.example.service.ClassroomService;
import org.example.service.CourseService;

import java.util.List;
import java.util.Scanner;

public class AdminController {
    private CourseService courseService;
    private ClassroomService classroomService;
    private Scanner scanner;

    public AdminController(Scanner scanner) {
        this.courseService = new CourseService();
        this.classroomService = new ClassroomService();
        this.scanner = scanner;
    }

    public void manageCourses() {
        while (true) {
            System.out.println("\n=== 课程管理 ===");
            System.out.println("1. 查看所有课程");
            System.out.println("2. 添加课程");
            System.out.println("3. 修改课程");
            System.out.println("4. 删除课程");
            System.out.println("0. 返回上级菜单");
            System.out.print("请选择: ");

            int choice = getIntInput();

            switch (choice) {
                case 1:
                    viewAllCourses();
                    break;
                case 2:
                    addCourse();
                    break;
                case 3:
                    updateCourse();
                    break;
                case 4:
                    deleteCourse();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("无效选择");
            }
        }
    }

    public void manageClassrooms() {
        while (true) {
            System.out.println("\n=== 教室管理 ===");
            System.out.println("1. 查看所有教室");
            System.out.println("2. 添加教室");
            System.out.println("3. 修改教室");
            System.out.println("4. 删除教室");
            System.out.println("0. 返回上级菜单");
            System.out.print("请选择: ");

            int choice = getIntInput();

            switch (choice) {
                case 1:
                    viewAllClassrooms();
                    break;
                case 2:
                    addClassroom();
                    break;
                case 3:
                    updateClassroom();
                    break;
                case 4:
                    String classroomId = null;
                    deleteClassroom(null);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("无效选择");
            }
        }
    }

    public void viewClassroomUsage() {
        List<Classroom> classrooms = classroomService.getAllClassrooms();
        System.out.println("\n=== 教室使用情况 ===");
        System.out.printf("%-10s %-10s %-8s %-20s%n", "教室号", "楼栋", "容量", "设备");
        System.out.println("-".repeat(50));
        for (Classroom classroom : classrooms) {
            System.out.printf("%-10s %-10s %-8d %-20s%n",
                    classroom.getClassroomId(), classroom.getBuilding(),
                    classroom.getCapacity(), classroom.getEquipment());
        }
    }

    private void viewAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        System.out.println("\n=== 所有课程 ===");
        System.out.printf("%-8s %-15s %-10s %-8s %-10s %-10s%n",
                "课程ID", "课程名", "教师ID", "星期", "节次", "教室");
        System.out.println("-".repeat(70));
        for (Course course : courses) {
            System.out.printf("%-8s %-15s %-10s %-8s %d-%d节 %-10s%n",
                    course.getCourseId(), course.getCourseName(), course.getTeacherId(),
                    course.getDayOfWeek(), course.getStartPeriod(), course.getEndPeriod(),
                    course.getClassroomId());
        }
    }

    private void addCourse() {
        System.out.println("\n=== 添加课程 ===");
        System.out.print("课程ID: ");
        String courseId = scanner.nextLine();
        System.out.print("课程名称: ");
        String courseName = scanner.nextLine();
        System.out.print("教师ID: ");
        String teacherId = scanner.nextLine();
        System.out.print("教室号: ");
        String classroomId = scanner.nextLine();
        System.out.print("星期(MONDAY-SUNDAY): ");
        String dayStr = scanner.nextLine();
        System.out.print("开始节次: ");
        int startPeriod = getIntInput();
        System.out.print("结束节次: ");
        int endPeriod = getIntInput();
        System.out.print("专业: ");
        String major = scanner.nextLine();
        System.out.print("班级: ");
        String className = scanner.nextLine();

        try {
            DayOfWeek day = DayOfWeek.valueOf(dayStr.toUpperCase());
            Course course = new Course(courseId, courseName, teacherId, classroomId,
                    day, startPeriod, endPeriod, major, className);
            if (courseService.addCourse(course)) {
                System.out.println("课程添加成功");
            } else {
                System.out.println("课程添加失败，课程ID可能已存在");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("无效的星期输入");
        }
    }

    private void updateCourse() {
        System.out.print("请输入要修改的课程ID: ");
        String courseId = scanner.nextLine();
        Course course = courseService.getCourseById(courseId);
        if (course == null) {
            System.out.println("课程不存在");
            return;
        }

        System.out.print("新课程名称(当前: " + course.getCourseName() + "): ");
        String newName = scanner.nextLine();
        if (!newName.isEmpty()) {
            course.setCourseName(newName);
        }

        System.out.print("新教室号(当前: " + course.getClassroomId() + "): ");
        String newClassroom = scanner.nextLine();
        if (!newClassroom.isEmpty()) {
            course.setClassroomId(newClassroom);
        }

        if (courseService.updateCourse(course)) {
            System.out.println("课程修改成功");
        } else {
            System.out.println("课程修改失败");
        }
    }

    private void deleteCourse() {
        System.out.print("请输入要删除的课程ID: ");
        String courseId = scanner.nextLine();
        if (courseService.deleteCourse(courseId)) {
            System.out.println("课程删除成功");
        } else {
            System.out.println("课程删除失败，课程可能不存在");
        }
    }

    private void viewAllClassrooms() {
        List<Classroom> classrooms = classroomService.getAllClassrooms();
        System.out.println("\n=== 所有教室 ===");
        System.out.printf("%-10s %-10s %-8s %-20s%n", "教室号", "楼栋", "容量", "设备");
        System.out.println("-".repeat(50));
        for (Classroom classroom : classrooms) {
            System.out.printf("%-10s %-10s %-8d %-20s%n",
                    classroom.getClassroomId(), classroom.getBuilding(),
                    classroom.getCapacity(), classroom.getEquipment());
        }
    }

    private void addClassroom() {
        System.out.println("\n=== 添加教室 ===");
        System.out.print("教室号: ");
        String classroomId = scanner.nextLine();
        System.out.print("楼栋: ");
        String building = scanner.nextLine();
        System.out.print("容量: ");
        int capacity = getIntInput();
        System.out.print("设备: ");
        String equipment = scanner.nextLine();

        Classroom classroom = new Classroom(classroomId, building, capacity, equipment);
        if (classroomService.addClassroom(classroom)) {
            System.out.println("教室添加成功");
        } else {
            System.out.println("教室添加失败，教室号可能已存在");
        }
    }

    private void updateClassroom() {
        System.out.print("请输入要修改的教室号: ");
        String classroomId = scanner.nextLine();
        Classroom classroom = classroomService.getClassroomById(classroomId);
        if (classroom == null) {
            System.out.println("教室不存在");
            return;
        }

        System.out.print("新楼栋(当前: " + classroom.getBuilding() + "): ");
        String newBuilding = scanner.nextLine();
        if (!newBuilding.isEmpty()) {
            classroom.setBuilding(newBuilding);
        }

        System.out.print("新容量(当前: " + classroom.getCapacity() + "): ");
        String capacityStr = scanner.nextLine();
        if (!capacityStr.isEmpty()) {
            try {
                classroom.setCapacity(Integer.parseInt(capacityStr));
            } catch (NumberFormatException e) {
                System.out.println("容量必须是数字");
            }
        }

        System.out.print("新设备(当前: " + classroom.getEquipment() + "): ");
        String newEquipment = scanner.nextLine();
        if (!newEquipment.isEmpty()) {
            classroom.setEquipment(newEquipment);
        }

        if (classroomService.updateClassroom(classroom)) {
            System.out.println("教室修改成功");
        } else {
            System.out.println("教室修改失败");
        }
    }

    private int getIntInput() {
        while (true) {
            try {
                int input = scanner.nextInt();
                scanner.nextLine(); // 消耗换行符
                return input;
            } catch (Exception e) {
                System.out.print("请输入有效数字: ");
                scanner.nextLine(); // 清除无效输入
            }
        }
    }

    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    public List<Classroom> getAllClassrooms() {
        return classroomService.getAllClassrooms();
    }
    public boolean deleteCourse(String courseId) {
        return courseService.deleteCourse(courseId);
    }

    public boolean deleteClassroom(String classroomId) {
        return classroomService.deleteClassroom(classroomId);
    }

}
