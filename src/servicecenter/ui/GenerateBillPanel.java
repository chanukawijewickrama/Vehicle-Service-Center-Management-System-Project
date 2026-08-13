package servicecenter.ui;

import servicecenter.manager.ServiceStation;
import servicecenter.model.Customer;
import servicecenter.model.Service;
import servicecenter.model.Vehicle;
import servicecenter.algorithms.Search;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class GenerateBillPanel extends JPanel {
    private MainFrame frame;
    private ServiceStation station;
    private JTextArea billArea;

    public GenerateBillPanel(MainFrame frame, ServiceStation station) {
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

        JLabel title = new JLabel("🧾 Generate Bill", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);

        // Center Panel
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(new Color(240, 248, 255));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // Top: Phone and Generate
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        topPanel.setBackground(new Color(240, 248, 255));

        topPanel.add(new JLabel("Customer Phone:"));
        JTextField phoneField = new JTextField(15);
        topPanel.add(phoneField);

        JButton generateBtn = new JButton("Generate Bill");
        generateBtn.setBackground(new Color(0, 102, 204));
        generateBtn.setForeground(Color.WHITE);
        generateBtn.setFocusPainted(false);
        generateBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        generateBtn.addActionListener(e -> generateBill(phoneField.getText().trim()));
        topPanel.add(generateBtn);

        centerPanel.add(topPanel, BorderLayout.NORTH);

        // Bill Area
        billArea = new JTextArea();
        billArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        billArea.setEditable(false);
        billArea.setBackground(new Color(255, 255, 255));
        billArea.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        JScrollPane scrollPane = new JScrollPane(billArea);
        scrollPane.setPreferredSize(new Dimension(500, 350));
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);
    }

    private void generateBill(String phone) {
        if (phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter phone number!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Customer customer = station.findCustomerByPhone(phone);
        if (customer == null) {
            JOptionPane.showMessageDialog(this, "Customer not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        List<Vehicle> customerVehicles = station.getVehiclesByPhone(phone);
        if (customerVehicles.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No vehicles found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        List<Service> services = new ArrayList<>();
        for (Vehicle v : customerVehicles) {
            for (Service s : station.completedServices) {
                if (s.getVehicleNumber().equals(v.number)) {
                    services.add(s);
                }
            }
        }

        if (services.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No completed services!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String vehiclesList = "";
        for (int i = 0; i < customerVehicles.size(); i++) {
            vehiclesList += customerVehicles.get(i).number;
            if (i < customerVehicles.size() - 1) vehiclesList += ", ";
        }

        double sub = 0;
        StringBuilder sb = new StringBuilder();
        sb.append("┌─────────────────────────────────────────────────────┐\n");
        sb.append("│                   VEHICLE SERVICE STATION            │\n");
        sb.append("│                        INVOICE                       │\n");
        sb.append("├─────────────────────────────────────────────────────┤\n");
        sb.append("│  Customer   : " + customer.name + "\n");
        sb.append("│  Phone      : " + customer.phone + "\n");
        sb.append("│  Vehicle(s) : " + vehiclesList + "\n");
        sb.append("├─────────────────────────────────────────────────────┤\n");
        sb.append("│  SERVICE DETAILS                                     │\n");
        sb.append("├─────────────────────────────────────────────────────┤\n");

        for (Service s : services) {
            sb.append(String.format("│  %-25s Rs. %-10.2f│\n", s.getServiceType(), s.getCost()));
            sub += s.getCost();
        }

        double charge = sub * 0.10;
        double total = sub + charge;
        sb.append("├─────────────────────────────────────────────────────┤\n");
        sb.append(String.format("│  Sub Total              Rs. %-10.2f│\n", sub));
        sb.append(String.format("│  Service Charge (10%%)    Rs. %-10.2f│\n", charge));
        sb.append(String.format("│  TOTAL                  Rs. %-10.2f│\n", total));
        sb.append("└─────────────────────────────────────────────────────┘\n");
        sb.append("          🚗 Thank You! Drive Safe!");

        billArea.setText(sb.toString());
    }
}