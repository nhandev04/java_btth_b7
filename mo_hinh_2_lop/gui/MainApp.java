package gui;

import javax.swing.*;
import java.awt.*;

public class MainApp extends JFrame {

    public MainApp() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Hệ thống Quản lý - Mô hình 2 lớp");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JButton btnNhanVien = new JButton("Quản lý Nhân Viên");
        JButton btnPhongBan = new JButton("Quản lý Phòng Ban");
        JButton btnThoat = new JButton("Thoát");

        Font buttonFont = new Font("Arial", Font.BOLD, 16);
        btnNhanVien.setFont(buttonFont);
        btnPhongBan.setFont(buttonFont);
        btnThoat.setFont(buttonFont);

        btnNhanVien.addActionListener(e -> openNhanVienGUI());
        btnPhongBan.addActionListener(e -> openPhongBanGUI());
        btnThoat.addActionListener(e -> System.exit(0));

        mainPanel.add(btnNhanVien);
        mainPanel.add(btnPhongBan);
        mainPanel.add(btnThoat);

        add(mainPanel);

        JLabel lblTitle = new JLabel("HỆ THỐNG QUẢN LÝ", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        add(lblTitle, BorderLayout.NORTH);
    }

    private void openNhanVienGUI() {
        NhanVienGUI gui = new NhanVienGUI();
        gui.setVisible(true);
    }

    private void openPhongBanGUI() {
        PhongBanGUI gui = new PhongBanGUI();
        gui.setVisible(true);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            MainApp app = new MainApp();
            app.setVisible(true);
        });
    }
}
