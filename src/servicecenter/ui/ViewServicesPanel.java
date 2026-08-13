package servicecenter.ui;

import servicecenter.manager.ServiceStation;
import servicecenter.model.Service;
import servicecenter.model.Vehicle;
import servicecenter.algorithms.Sort;

import javax.swing.*;
import java.awt.*;

public class ViewServicesPanel extends JPanel {
    public ViewServicesPanel(MainFrame frame, ServiceStation station) {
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

        JLabel title = new JLabel("📋 View Services", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);

        // Table
        String[] columns = {"No", "Service ID", "Service Type", "Cost", "Vehicle"};
        Object[][] data = getServiceData(station);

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

        double total = 0;
        for (Service s : station.completedServices) {
            total += s.getCost();
        }

        JLabel totalLabel = new JLabel("Total Revenue: Rs. " + String.format("%.2f", total));
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        totalLabel.setForeground(new Color(0, 153, 76));
        footer.add(totalLabel);

        JLabel countLabel = new JLabel(" | Completed: " + station.completedServices.size());
        countLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        countLabel.setForeground(Color.GRAY);
        footer.add(countLabel);

        add(footer, BorderLayout.SOUTH);
    }

    private Object[][] getServiceData(ServiceStation station) {
        if (station.completedServices.isEmpty()) {
            return new Object[][]{{"", "", "No services", "", ""}};
        }

        Service[] sorted = station.completedServices.toArray(new Service[0]);
        Sort.bubbleSort(sorted);

        Object[][] data = new Object[sorted.length][5];
        for (int i = 0; i < sorted.length; i++) {
            Service s = sorted[i];
            data[i][0] = i + 1;
            data[i][1] = s.getServiceId();
            data[i][2] = s.getServiceType();
            data[i][3] = "Rs. " + String.format("%.2f", s.getCost());
            data[i][4] = s.getVehicleNumber();
        }
        return data;
    }
}