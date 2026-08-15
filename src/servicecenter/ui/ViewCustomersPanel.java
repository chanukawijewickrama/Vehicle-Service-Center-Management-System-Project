package servicecenter.ui;

import servicecenter.manager.ServiceStation;
import servicecenter.model.Customer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ViewCustomersPanel extends JPanel {
    private final MainFrame frame;
    private final ServiceStation station;
    private JTable table;
    private DefaultTableModel tableModel;

    public ViewCustomersPanel(MainFrame frame, ServiceStation station) {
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

        JLabel title = new JLabel("👥 View Customers", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.CENTER);

        // Refresh Button in Header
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
        String[] columns = {"No", "Name", "Phone", "Address", "Vehicles"};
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

        JLabel totalLabel = new JLabel("Total Customers: " + station.customers.size());
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        totalLabel.setForeground(new Color(0, 102, 204));
        footer.add(totalLabel);

        JLabel setLabel = new JLabel(" | Set ADT: " + station.customerPhoneSet);
        setLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        setLabel.setForeground(Color.GRAY);
        footer.add(setLabel);

        add(footer, BorderLayout.SOUTH);

        // Load initial data
        refreshTable();
    }

    // ===== REFRESH METHOD =====
    private void refreshTable() {
        tableModel.setRowCount(0); // Clear table
        List<Customer> customers = station.customers;

        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            int vehicleCount = station.getVehiclesByPhone(c.phone).size();
            Object[] row = {
                    i + 1,
                    c.name,
                    c.phone,
                    c.address,
                    vehicleCount
            };
            tableModel.addRow(row);
        }

        // Update footer
        Component[] comps = ((JPanel) getComponent(2)).getComponents();
        for (Component comp : comps) {
            if (comp instanceof JLabel) {
                JLabel label = (JLabel) comp;
                if (label.getText().startsWith("Total Customers:")) {
                    label.setText("Total Customers: " + customers.size());
                }
                if (label.getText().contains("Set ADT:")) {
                    label.setText(" | Set ADT: " + station.customerPhoneSet);
                }
            }
        }
    }
}