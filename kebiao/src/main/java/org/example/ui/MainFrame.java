// src/main/java/org/example/ui/MainFrame.java
package org.example.ui;

import org.example.entity.User;
import org.example.entity.DayOfWeek;
import org.example.controller.StudentController;
import org.example.controller.TeacherController;
import org.example.controller.AdminController;
import org.example.entity.Course;
import org.example.entity.Classroom;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class MainFrame extends JFrame {
    private User currentUser;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private StudentController studentController;
    private TeacherController teacherController;
    private AdminController adminController;

    public MainFrame(User user) {
        this.currentUser = user;

        // 根据用户角色初始化相应的控制器
        switch (currentUser.getRole()) {
            case STUDENT:
                studentController = new StudentController(currentUser);
                break;
            case TEACHER:
                teacherController = new TeacherController(currentUser);
                break;
            case ADMIN:
                adminController = new AdminController(new java.util.Scanner(System.in));
                break;
        }

        initializeUI();
    }

    private void initializeUI() {
        setTitle("课表管理系统 - " + currentUser.getName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        // 创建卡片布局
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // 根据用户角色创建不同的面板
        switch (currentUser.getRole()) {
            case STUDENT:
                createStudentUI();
                break;
            case TEACHER:
                createTeacherUI();
                break;
            case ADMIN:
                createAdminUI();
                break;
        }

        // 菜单栏
        createMenuBar();

        add(mainPanel);
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // 文件菜单
        JMenu fileMenu = new JMenu("文件");
        JMenuItem logoutItem = new JMenuItem("退出登录");
        JMenuItem exitItem = new JMenuItem("退出系统");

        logoutItem.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(this,
                    "确定要退出登录吗？", "确认", JOptionPane.YES_NO_OPTION);
            if (result == JOptionPane.YES_OPTION) {
                dispose();
                new LoginFrame(() -> {}).setVisible(true);
            }
        });

        exitItem.addActionListener(e -> System.exit(0));

        fileMenu.add(logoutItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
    }

    private void createStudentUI() {
        JPanel studentPanel = new JPanel(new BorderLayout());

        // 顶部按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton weekTimetableBtn = new JButton("本周课表");
        JButton todayTimetableBtn = new JButton("今日课表");
        JButton dailyTimetableBtn = new JButton("按天查看");

        buttonPanel.add(weekTimetableBtn);
        buttonPanel.add(todayTimetableBtn);
        buttonPanel.add(dailyTimetableBtn);

        // 课表面板 - 使用表格显示
        JTable timetableTable = new JTable();
        timetableTable.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(timetableTable);

        // 按钮事件
        weekTimetableBtn.addActionListener(e -> {
            displayStudentTimetable(timetableTable, null);
        });

        todayTimetableBtn.addActionListener(e -> {
            displayStudentTimetable(timetableTable, DayOfWeek.MONDAY); // 简化：显示周一
        });

        dailyTimetableBtn.addActionListener(e -> {
            String[] days = {"MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY"};
            String selectedDay = (String) JOptionPane.showInputDialog(this,
                    "选择星期:", "按天查看",
                    JOptionPane.QUESTION_MESSAGE, null, days, days[0]);

            if (selectedDay != null) {
                DayOfWeek day = DayOfWeek.valueOf(selectedDay);
                displayStudentTimetable(timetableTable, day);
            }
        });

        studentPanel.add(buttonPanel, BorderLayout.NORTH);
        studentPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(studentPanel, "student");
        cardLayout.show(mainPanel, "student");

        // 默认显示本周课表
        weekTimetableBtn.doClick();
    }

    private void displayStudentTimetable(JTable table, DayOfWeek day) {
        List<Course> courses = studentController.getStudentTimetable(currentUser.getId());

        if (day != null) {
            // 过滤指定天的课程
            courses = courses.stream()
                    .filter(course -> course.getDayOfWeek() == day)
                    .toList();
        }

        // 创建表格模型
        String[] columns = {"课程ID", "课程名称", "星期", "开始节次", "结束节次", "教室", "教师"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (Course course : courses) {
            model.addRow(new Object[]{
                    course.getCourseId(),
                    course.getCourseName(),
                    course.getDayOfWeek(),
                    course.getStartPeriod(),
                    course.getEndPeriod(),
                    course.getClassroomId(),
                    course.getTeacherId()
            });
        }

        table.setModel(model);
    }

    private void createTeacherUI() {
        JPanel teacherPanel = new JPanel(new BorderLayout());

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton scheduleBtn = new JButton("查看授课安排");
        JButton updateCourseBtn = new JButton("修改课程信息");

        buttonPanel.add(scheduleBtn);
        buttonPanel.add(updateCourseBtn);

        JTable scheduleTable = new JTable();
        scheduleTable.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(scheduleTable);

        scheduleBtn.addActionListener(e -> {
            displayTeacherSchedule(scheduleTable);
        });

        updateCourseBtn.addActionListener(e -> {
            showUpdateCourseDialog();
        });

        teacherPanel.add(buttonPanel, BorderLayout.NORTH);
        teacherPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(teacherPanel, "teacher");
        cardLayout.show(mainPanel, "teacher");

        scheduleBtn.doClick();
    }

    private void displayTeacherSchedule(JTable table) {
        List<Course> courses = teacherController.getTeacherTimetable(currentUser.getId());

        String[] columns = {"课程ID", "课程名称", "星期", "节次", "教室", "班级", "专业"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (Course course : courses) {
            model.addRow(new Object[]{
                    course.getCourseId(),
                    course.getCourseName(),
                    course.getDayOfWeek(),
                    course.getStartPeriod() + "-" + course.getEndPeriod() + "节",
                    course.getClassroomId(),
                    course.getClassName(),
                    course.getMajor()
            });
        }

        table.setModel(model);
    }

    private void createAdminUI() {
        JPanel adminPanel = new JPanel(new BorderLayout());
        JTabbedPane tabbedPane = new JTabbedPane();

        // 课程管理标签
        JPanel coursePanel = createCourseManagementPanel();
        tabbedPane.addTab("课程管理", coursePanel);

        // 教室管理标签
        JPanel classroomPanel = createClassroomManagementPanel();
        tabbedPane.addTab("教室管理", classroomPanel);

        adminPanel.add(tabbedPane, BorderLayout.CENTER);
        mainPanel.add(adminPanel, "admin");
        cardLayout.show(mainPanel, "admin");
    }

    private JPanel createCourseManagementPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton refreshBtn = new JButton("刷新");
        JButton addCourseBtn = new JButton("添加课程");
        JButton updateCourseBtn = new JButton("修改课程");
        JButton deleteCourseBtn = new JButton("删除课程");

        buttonPanel.add(refreshBtn);
        buttonPanel.add(addCourseBtn);
        buttonPanel.add(updateCourseBtn);
        buttonPanel.add(deleteCourseBtn);

        // 课程表格
        JTable coursesTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(coursesTable);

        // 按钮事件
        refreshBtn.addActionListener(e -> refreshCoursesTable(coursesTable));
        addCourseBtn.addActionListener(e -> showAddCourseDialog());
        updateCourseBtn.addActionListener(e -> showAdminUpdateCourseDialog(coursesTable));
        deleteCourseBtn.addActionListener(e -> deleteCourse(coursesTable));

        panel.add(buttonPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        // 初始加载数据
        refreshCoursesTable(coursesTable);

        return panel;
    }

    private void refreshCoursesTable(JTable table) {
        List<Course> courses = adminController.getAllCourses();
        String[] columns = {"课程ID", "课程名称", "教师ID", "星期", "开始节次", "结束节次", "教室", "班级", "专业"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (Course course : courses) {
            model.addRow(new Object[]{
                    course.getCourseId(),
                    course.getCourseName(),
                    course.getTeacherId(),
                    course.getDayOfWeek(),
                    course.getStartPeriod(),
                    course.getEndPeriod(),
                    course.getClassroomId(),
                    course.getClassName(),
                    course.getMajor()
            });
        }

        table.setModel(model);
    }

    private JPanel createClassroomManagementPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton refreshBtn = new JButton("刷新");
        JButton addClassroomBtn = new JButton("添加教室");
        JButton updateClassroomBtn = new JButton("修改教室");
        JButton deleteClassroomBtn = new JButton("删除教室");

        buttonPanel.add(refreshBtn);
        buttonPanel.add(addClassroomBtn);
        buttonPanel.add(updateClassroomBtn);
        buttonPanel.add(deleteClassroomBtn);

        JTable classroomsTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(classroomsTable);

        refreshBtn.addActionListener(e -> refreshClassroomsTable(classroomsTable));
        addClassroomBtn.addActionListener(e -> showAddClassroomDialog());
        updateClassroomBtn.addActionListener(e -> showUpdateClassroomDialog(classroomsTable));
        deleteClassroomBtn.addActionListener(e -> deleteClassroom(classroomsTable));

        panel.add(buttonPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        refreshClassroomsTable(classroomsTable);

        return panel;
    }

    private void refreshClassroomsTable(JTable table) {
        List<Classroom> classrooms = adminController.getAllClassrooms();
        String[] columns = {"教室号", "楼栋", "容量", "设备"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (Classroom classroom : classrooms) {
            model.addRow(new Object[]{
                    classroom.getClassroomId(),
                    classroom.getBuilding(),
                    classroom.getCapacity(),
                    classroom.getEquipment()
            });
        }

        table.setModel(model);
    }

    // 以下是一些对话框方法，需要根据实际业务逻辑完善
    private void showUpdateCourseDialog() {
        // 教师修改课程信息的对话框
        JTextField courseIdField = new JTextField();
        JTextField newNameField = new JTextField();
        JTextField newClassroomField = new JTextField();

        Object[] message = {
                "课程ID:", courseIdField,
                "新课程名称:", newNameField,
                "新教室号:", newClassroomField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "修改课程信息",
                JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            boolean success = teacherController.updateCourseInfo(
                    courseIdField.getText(),
                    newNameField.getText(),
                    newClassroomField.getText()
            );

            if (success) {
                JOptionPane.showMessageDialog(this, "修改成功");
            } else {
                JOptionPane.showMessageDialog(this, "修改失败");
            }
        }
    }

    private void showAddCourseDialog() {
        // 添加课程的对话框实现
        JOptionPane.showMessageDialog(this, "添加课程功能待实现");
    }

    private void showAdminUpdateCourseDialog(JTable table) {
        // 管理员修改课程的对话框实现
        JOptionPane.showMessageDialog(this, "管理员修改课程功能待实现");
    }

    private void deleteCourse(JTable table) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            String courseId = (String) table.getValueAt(selectedRow, 0);
            int confirm = JOptionPane.showConfirmDialog(this,
                    "确定要删除课程 " + courseId + " 吗？", "确认删除", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                boolean success = adminController.deleteCourse(courseId);
                if (success) {
                    JOptionPane.showMessageDialog(this, "删除成功");
                    refreshCoursesTable(table);
                } else {
                    JOptionPane.showMessageDialog(this, "删除失败");
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "请选择要删除的课程");
        }
    }

    private void showAddClassroomDialog() {
        // 添加教室的对话框实现
        JOptionPane.showMessageDialog(this, "添加教室功能待实现");
    }

    private void showUpdateClassroomDialog(JTable table) {
        // 修改教室的对话框实现
        JOptionPane.showMessageDialog(this, "修改教室功能待实现");
    }

    private void deleteClassroom(JTable table) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            String classroomId = (String) table.getValueAt(selectedRow, 0);
            int confirm = JOptionPane.showConfirmDialog(this,
                    "确定要删除教室 " + classroomId + " 吗？", "确认删除", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                boolean success = adminController.deleteClassroom(classroomId);
                if (success) {
                    JOptionPane.showMessageDialog(this, "删除成功");
                    refreshClassroomsTable(table);
                } else {
                    JOptionPane.showMessageDialog(this, "删除失败");
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "请选择要删除的教室");
        }
    }
}