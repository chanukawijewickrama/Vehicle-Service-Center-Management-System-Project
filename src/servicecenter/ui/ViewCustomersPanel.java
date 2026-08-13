package servicecenter.ui;

import servicecenter.manager.ServiceStation;
import servicecenter.model.Customer;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ViewCustomersPanel extends JPanel {
    public ViewCustomersPanel(MainFrame frame, ServiceStation station) {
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

        add(header, BorderLayout.NORTH);

        // Table
        String[] columns = {"No", "Name", "Phone", "Address", "Vehicles"};
        Object[][] data = getCustomerData(station);

        JTable table = new JTable(data, columns);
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
    }

    private Object[][] getCustomerData(ServiceStation station) {
        List<Customer> customers = station.customers;
        Object[][] data = new Object[customers.size()][5];
        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            data[i][0] = i + 1;
            data[i][1] = c.name;
            data[i][2] = c.phone;
            data[i][3] = c.address;
            data[i][4] = station.getVehiclesByPhone(c.phone).size();
        }
        return data;
    }
}