package servicecenter.ui;

import servicecenter.manager.ServiceStation;
import javax.swing.*;
import java.awt.*;

public class ComplexityPanel extends JPanel {

    // ===== Constructor (Warning Fix: @SuppressWarnings for unused parameter) =====
    @SuppressWarnings("unused")
    public ComplexityPanel(MainFrame frame, ServiceStation station) {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 248, 255));

        // Header extracted to a separate method (Warning Fix #3)
        add(createHeader(frame), BorderLayout.NORTH);

        // Content using Text Block (Warning Fix #2)
        JTextArea area = new JTextArea();
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));
        area.setEditable(false);
        area.setBackground(Color.WHITE);
        area.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // ===== Text Block (Replaces StringBuilder) =====
        String content = """
                ╔═══════════════════════════════════════════════════════════════════════╗
                ║                    COMPLEXITY ANALYSIS (Task 4)                      ║
                ╠═══════════════════════════════════════════════════════════════════════╣

                ┌─────────────────────────────────────────────────────────────────────────┐
                │  DATA STRUCTURES                                                         │
                ├─────────────────────────────────────────────────────────────────────────┤
                │  DS                   Best         Average      Worst        Space      │
                ├─────────────────────────────────────────────────────────────────────────┤
                │  Linked List          O(1)         O(n)         O(n)         O(n)       │
                │  Stack                O(1)         O(1)         O(1)         O(n)       │
                │  Queue                O(1)         O(1)         O(1)         O(n)       │
                │  BST                  O(log n)     O(log n)     O(n)         O(n)       │
                │  AVL Tree             O(log n)     O(log n)     O(log n)     O(n)       │
                │  Hash Table           O(1)         O(1)         O(n)         O(n)       │
                │  Set ADT              O(1)         O(1)         O(n)         O(n)       │
                │  Graph (BFS/DFS)      O(V+E)       O(V+E)       O(V+E)       O(V)       │
                └─────────────────────────────────────────────────────────────────────────┘

                ┌─────────────────────────────────────────────────────────────────────────┐
                │  ALGORITHMS                                                             │
                ├─────────────────────────────────────────────────────────────────────────┤
                │  Algorithm           Best         Average      Worst        Space      │
                ├─────────────────────────────────────────────────────────────────────────┤
                │  Linear Search       O(1)         O(n)         O(n)         O(1)       │
                │  Bubble Sort         O(n)         O(n²)        O(n²)        O(1)       │
                │  Selection Sort      O(n²)        O(n²)        O(n²)        O(1)       │
                │  Insertion Sort      O(n)         O(n²)        O(n²)        O(1)       │
                │  Merge Sort          O(n log n)   O(n log n)   O(n log n)   O(n)       │
                │  Quick Sort          O(n log n)   O(n log n)   O(n²)        O(log n)   │
                └─────────────────────────────────────────────────────────────────────────┘

                ┌─────────────────────────────────────────────────────────────────────────┐
                │  OPERATION COMPLEXITY IN SYSTEM                                        │
                ├─────────────────────────────────────────────────────────────────────────┤
                │  Register Vehicle  : O(1) + O(log n) + O(log n) + O(1) + O(1)          │
                │                    = O(log n)                                           │
                │  Book Service      : O(1) per service (Queue + Stack)                  │
                │  Process Service   : O(1) + O(1) + O(n) = O(n)                         │
                │  View Services     : O(n²) (Bubble Sort)                                │
                │  Generate Bill     : O(n) (Linear Search)                               │
                │  View Customers    : O(n) (Iterate through list)                        │
                └─────────────────────────────────────────────────────────────────────────┘

                  📌 n = Number of elements in the data structure
                  📌 V = Number of vertices, E = Number of edges (for Graph)
                  📌 All complexities are theoretical based on standard implementations
                """;

        area.setText(content);
        JScrollPane scrollPane = new JScrollPane(area);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);
    }

    // ===== Extracted Header Method (Warning Fix #3) =====
    private JPanel createHeader(MainFrame frame) {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(0, 51, 102));
        header.setPreferredSize(new Dimension(900, 60));

        JButton backBtn = new JButton("← Back");
        backBtn.setFont(new Font("Arial", Font.BOLD, 14));
        backBtn.setBackground(Color.WHITE);
        backBtn.setForeground(new Color(0, 51, 102));
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(_ -> frame.showPanel("HOME"));
        header.add(backBtn, BorderLayout.WEST);

        JLabel title = new JLabel("📊 Complexity Analysis (Task 4)", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.CENTER);

        return header;
    }
}