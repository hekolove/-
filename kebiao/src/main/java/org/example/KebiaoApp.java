package org.example;
import org.example.ui.LoginFrame;
public class KebiaoApp {
    public static void main(String[] args) {
        // 使用SwingUtilities确保线程安全
        javax.swing.SwingUtilities.invokeLater(() -> {
            // 显示登录界面
            new LoginFrame(() -> {
                // 登录成功后的回调，这里可以打开主界面
                System.out.println("登录成功，准备打开主界面...");
            }).setVisible(true);
        });
    }
}