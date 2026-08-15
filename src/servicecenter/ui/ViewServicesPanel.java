package servicecenter.ui;

import servicecenter.manager.ServiceStation;
import servicecenter.model.Service;
import servicecenter.algorithms.Sort;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ViewServicesPanel extends JPanel {
    private final MainFrame frame;
    private final ServiceStation station;
    private JTable table;
    private DefaultTableModel tableModel;
    private JLabel totalLabel;
    private JLabel countLabel;

    public ViewServicesPanel(MainFrame frame, ServiceStation station) {
        this.frame = frame;
        this.station = station;
        setLayout(new BorderLayout());
        setBackground(new Color(240, 248, 255));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(0, 102, 204));
        header.setPreferredSize(new Dimension(850, 60));

        JButton backBtn = new JButton("← Back");
        backBtn.setFont(new Font("Arial", Font.BOLD, 14));
        backBtn.setBackground(Color.WHITE);
        backBtn.setForeground(new Color(0, 102, 204));
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(e -> frame.showPanel("HOME"));
        header.add(backBtn, BorderLayout.WEST);

        JLabel title = new JLabel("📋 View Services (Bubble Sort)", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.CENTER);

        // Refresh Button
        JButton refreshBtn = new JButton("🔄 Refresh");
        refreshBtn.setFont(new Font("Arial", Font.BOLD, 14));
        refreshBtn.setBackground(Color.WHITE);
        refreshBtn.setForeground(new Color(0, 102, 204));
        refreshBtn.setFocusPainted(false);
        refreshBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshBtn.addActionListener(e -> refreshTable());
        header.add(refreshBtn, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // Table
        String[] columns = {"No", "Service ID", "Service Type", "Cost", "Vehicle"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(0, 102, 204));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setBackground(new Color(255, 255, 255));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(scrollPane, BorderLayout.CENTER);

        // Footer
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.setBackground(new Color(240, 248, 255));

        JLabel sortLabel = new JLabel("📊 Sorted by Cost using Bubble Sort");
        sortLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        sortLabel.setForeground(new Color(0, 102, 204));
        footer.add(sortLabel);

        totalLabel = new JLabel("💰 Total Revenue: Rs. 0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        totalLabel.setForeground(new Color(0, 153, 76));
        footer.add(totalLabel);

        countLabel = new JLabel(" | Completed: 0");
        countLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        countLabel.setForeground(Color.GRAY);
        footer.add(countLabel);

        add(footer, BorderLayout.SOUTH);

        // Load initial data
        refreshTable();
    }

    // ===== REFRESH METHOD =====
    private void refreshTable() {
        tableModel.setRowCount(0); // Clear table

        if (station.completedServices.isEmpty()) {
            tableModel.addRow(new Object[]{"", "", "No services", "", ""});
            totalLabel.setText("💰 Total Revenue: Rs. 0.00");
            countLabel.setText(" | Completed: 0");
            return;
        }

        Service[] sorted = station.completedServices.toArray(new Service[0]);
        Sort.bubbleSort(sorted);

        double total = 0;
        for (int i = 0; i < sorted.length; i++) {
            Service s = sorted[i];
            tableModel.addRow(new Object[]{
                    i + 1,
                    s.getServiceId(),
                    s.getServiceType(),
                    "Rs. " + String.format("%.2f", s.getCost()),
                    s.getVehicleNumber()
            });
            total += s.getCost();
        }

        totalLabel.setText("💰 Total Revenue: Rs. " + String.format("%.2f", total));
        countLabel.setText(" | Completed: " + sorted.length);
    }
}