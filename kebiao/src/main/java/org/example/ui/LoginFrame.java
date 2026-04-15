// src/main/java/org/example/ui/LoginFrame.java
package org.example.ui;

import org.example.entity.User;
import org.example.service.AuthenticationService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {
    private JTextField idField;
    private JPasswordField passwordField;
    private AuthenticationService authService;
    private Runnable onLoginSuccess;

    public LoginFrame(Runnable onLoginSuccess) {
        this.authService = new AuthenticationService();
        this.onLoginSuccess = onLoginSuccess;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("课表管理系统 - 登录");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        // 主面板
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 标题
        JLabel titleLabel = new JLabel("课表管理系统", JLabel.CENTER);
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 120, 215));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // 表单面板
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JLabel idLabel = new JLabel("用户ID:");
        idLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        idField = new JTextField();

        JLabel passwordLabel = new JLabel("密码:");
        passwordLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        passwordField = new JPasswordField();

        formPanel.add(idLabel);
        formPanel.add(idField);
        formPanel.add(passwordLabel);
        formPanel.add(passwordField);

        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton loginButton = new JButton("登录");
        JButton cancelButton = new JButton("取消");

        loginButton.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        cancelButton.setFont(new Font("微软雅黑", Font.PLAIN, 14));

        loginButton.setBackground(new Color(0, 120, 215));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);

        loginButton.addActionListener(new LoginAction());
        cancelButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(loginButton);
        buttonPanel.add(cancelButton);

        // 添加组件到主面板
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // 回车键登录
        getRootPane().setDefaultButton(loginButton);
    }

    private class LoginAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String id = idField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (id.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(LoginFrame.this,
                        "请输入用户名和密码", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }

            User user = authService.login(id, password);
            if (user != null) {
                JOptionPane.showMessageDialog(LoginFrame.this,
                        "登录成功！欢迎 " + user.getName(), "成功", JOptionPane.INFORMATION_MESSAGE);
                dispose(); // 关闭登录窗口
                // 打开主界面
                new MainFrame(user).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(LoginFrame.this,
                        "登录失败，请检查用户名和密码", "错误", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}