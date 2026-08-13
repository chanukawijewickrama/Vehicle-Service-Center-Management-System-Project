package servicecenter.ui;

import javax.swing.*;
import java.awt.*;

public class HomePanel extends JPanel {
    public HomePanel(MainFrame frame) {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 248, 255));

        // Title
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(0, 102, 204));
        topPanel.setPreferredSize(new Dimension(850, 80));

        JLabel title = new JLabel("🚗 AutoCare Service Center", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        topPanel.add(title, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);

        // Buttons
        JPanel btnPanel = new JPanel(new GridLayout(3, 2, 20, 15));
        btnPanel.setBackground(new Color(240, 248, 255));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));

        String[][] btns = {
                {"🚗 Register Vehicle", "REGISTER"},
                {"🔧 Book Service", "BOOK"},
                {"⚙️ Process Service", "PROCESS"},
                {"📋 View Services", "VIEW"},
                {"🧾 Generate Bill", "BILL"},
                {"👥 View Customers", "CUSTOMERS"}
        };

        for (String[] b : btns) {
            JButton btn = new JButton(b[0]);
            btn.setFont(new Font("Arial", Font.BOLD, 16));
            btn.setBackground(new Color(0, 102, 204));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.addActionListener(e -> frame.showPanel(b[1]));
            btnPanel.add(btn);
        }

        add(btnPanel, BorderLayout.CENTER);

        // Footer
        JPanel footer = new JPanel();
        footer.setBackground(new Color(240, 248, 255));
        JLabel footerLabel = new JLabel("Developed by Group 38");
        footerLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        footerLabel.setForeground(Color.GRAY);
        footer.add(footerLabel);
        add(footer, BorderLayout.SOUTH);
    }
}