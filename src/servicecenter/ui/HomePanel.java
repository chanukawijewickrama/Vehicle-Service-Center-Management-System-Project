package servicecenter.ui;

import javax.swing.*;
import java.awt.*;

public class HomePanel extends JPanel {
    public HomePanel(MainFrame frame) {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 248, 255));

        // Top Panel - Title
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

        // Task Display Panel
        JPanel taskPanel = new JPanel(new GridLayout(2, 3, 10, 10));
        taskPanel.setBackground(new Color(240, 248, 255));
        taskPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 5, 20));

        String[][] tasks = {
                {"📊 Task 1", "Linear DS: Arrays, Linked List, Stack, Queue"},
                {"🗂️ Task 2", "Hashing: Hash Table, Set ADT"},
                {"⚡ Task 3", "Search: Linear Search, Sort: Bubble Sort"},
                {"📈 Task 4", "Complexity Analysis"},
                {"🌳 Task 5", "Trees: BST, AVL Tree"},
                {"🔗 Task 6", "Graphs: BFS, DFS"}
        };

        for (String[] t : tasks) {
            JPanel p = new JPanel(new BorderLayout());
            p.setBackground(Color.WHITE);
            p.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(0, 102, 204), 1),
                    BorderFactory.createEmptyBorder(8, 12, 8, 12)
            ));

            JLabel titleLabel = new JLabel(t[0]);
            titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
            titleLabel.setForeground(new Color(0, 102, 204));
            p.add(titleLabel, BorderLayout.NORTH);

            JLabel descLabel = new JLabel(t[1]);
            descLabel.setFont(new Font("Arial", Font.PLAIN, 11));
            descLabel.setForeground(Color.DARK_GRAY);
            p.add(descLabel, BorderLayout.CENTER);

            taskPanel.add(p);
        }

        add(taskPanel, BorderLayout.CENTER);

        // Main Menu Buttons
        JPanel btnPanel = new JPanel(new GridLayout(2, 4, 15, 12));
        btnPanel.setBackground(new Color(240, 248, 255));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 20, 30));

        String[][] btns = {
                {"🚗 Register Vehicle", "REGISTER", "Register new vehicle with customer"},
                {"🔧 Book Service", "BOOK", "Book services using Queue (FIFO)"},
                {"⚙️ Process Service", "PROCESS", "Process next service from Queue"},
                {"📋 View Services", "VIEW", "View services sorted by Bubble Sort"},
                {"🧾 Generate Bill", "BILL", "Generate invoice with Linear Search"},
                {"👥 View Customers", "CUSTOMERS", "View all customers with Set ADT"},
                {"📊 Complexity", "COMPLEXITY", "View all complexity analysis"},  // <-- මෙය හරිද check කරන්න
                {"🚪 Exit", "EXIT", "Exit the application"}
        };

        for (String[] b : btns) {
            JButton btn = new JButton(b[0]);
            btn.setFont(new Font("Arial", Font.BOLD, 14));

            if (b[0].contains("Exit")) {
                btn.setBackground(new Color(204, 0, 0));
                btn.setForeground(Color.WHITE);
                btn.addActionListener(e -> System.exit(0));
            } else {
                btn.setBackground(new Color(0, 102, 204));
                btn.setForeground(Color.WHITE);
                // ===== මෙය හරියට MAP වෙනවා =====
                btn.addActionListener(e -> frame.showPanel(b[1])); // b[1] = "COMPLEXITY"
            }

            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 5));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.setToolTipText(b[2]);
            btnPanel.add(btn);
        }

        add(btnPanel, BorderLayout.SOUTH);
    }
}