package vn.edu.giadinh.presentation;

import javax.swing.*;
import java.awt.*;

public class HomeViewUI extends JPanel {
    public HomeViewUI() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 250, 255)); // Nền nhẹ xanh nhạt

        // ===== Tạo tiêu đề =====
        JLabel title = new JLabel("TRANG CHỦ PHẦN MỀM QUẢN LÝ SIÊU THỊ", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(33, 66, 99));
        title.setBorder(BorderFactory.createEmptyBorder(50, 20, 50, 20));

        // ===== Bọc panel trung tâm =====
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 250, 255));
        panel.add(title, BorderLayout.CENTER);

        add(panel, BorderLayout.CENTER);
    }
}
