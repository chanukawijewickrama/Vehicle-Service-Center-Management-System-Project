package servicecenter.ui;

import javax.swing.*;
import java.awt.*;

public class HomePanel extends JPanel {
    public HomePanel(MainFrame frame) {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 248, 255));

        // ===== TOP PANEL - Title =====
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(0, 51, 102));
        topPanel.setPreferredSize(new Dimension(900, 90));

        JLabel title = new JLabel("🚗 AutoCare Service Center", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(Color.WHITE);
        topPanel.add(title, BorderLayout.NORTH);

        JLabel subTitle = new JLabel("Vehicle Service Management System - Group 38", JLabel.CENTER);
        subTitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subTitle.setForeground(new Color(200, 220, 255));
        topPanel.add(subTitle, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        // ===== BUTTON PANEL ONLY (Task Labels ඉවත් කරලා) =====
        JPanel btnPanel = new JPanel(new GridLayout(2, 4, 15, 15));
        btnPanel.setBackground(new Color(240, 248, 255));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));

        String[][] btns = {
                {"🚗 Register Vehicle", "REGISTER"},
                {"🔧 Book Service", "BOOK"},
                {"⚙️ Process Service", "PROCESS"},
                {"📋 View Services", "VIEW"},
                {"🧾 Generate Bill", "BILL"},
                {"👥 View Customers", "CUSTOMERS"},
                {"📊 Complexity", "COMPLEXITY"},
                {"🚪 Exit", "EXIT"}
        };

        for (String[] b : btns) {
            JButton btn = new JButton(b[0]);
            btn.setFont(new Font("Arial", Font.BOLD, 16));

            if (b[0].contains("Exit")) {
                btn.setBackground(new Color(204, 0, 0));
                btn.setForeground(Color.WHITE);
                btn.addActionListener(e -> System.exit(0));
            } else {
                btn.setBackground(new Color(0, 102, 204));
                btn.setForeground(Color.WHITE);
                btn.addActionListener(e -> frame.showPanel(b[1]));
            }

            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btnPanel.add(btn);
        }

        add(btnPanel, BorderLayout.CENTER);

        // ===== FOOTER =====
        JPanel footer = new JPanel();
        footer.setBackground(new Color(240, 248, 255));
        JLabel footerLabel = new JLabel("Developed by Group 38");
        footerLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        footerLabel.setForeground(Color.GRAY);
        footer.add(footerLabel);
        add(footer, BorderLayout.SOUTH);
    }
}