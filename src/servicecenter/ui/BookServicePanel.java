package servicecenter.ui;

import servicecenter.manager.ServiceStation;
import servicecenter.model.Customer;
import servicecenter.model.Service;
import servicecenter.model.Vehicle;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BookServicePanel extends JPanel {
    private final MainFrame frame;
    private final ServiceStation station;

    private JTextField phoneField, serviceIdField;
    private JComboBox<String> vehicleCombo, serviceCombo;
    private final DefaultListModel<String> serviceListModel;
    private JList<String> serviceList;
    private JLabel totalLabel;
    private List<String> selectedServices;
    private List<Double> selectedCosts;
    private double totalCost;

    public BookServicePanel(MainFrame frame, ServiceStation station) {
        this.frame = frame;
        this.station = station;
        this.selectedServices = new ArrayList<>();
        this.selectedCosts = new ArrayList<>();
        this.totalCost = 0;

        setLayout(new BorderLayout());
        setBackground(new Color(0, 0, 0, 0));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(0, 102, 204, 0));
        header.setPreferredSize(new Dimension(850, 60));

        JButton backBtn = new JButton("← Back");
        backBtn.setFont(new Font("Arial", Font.BOLD, 14));
        backBtn.setBackground(Color.WHITE);
        backBtn.setForeground(new Color(0, 102, 204, 0));
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(e -> frame.showPanel("HOME"));
        header.add(backBtn, BorderLayout.WEST);

        JLabel title = new JLabel("🔧 Book Service (Queue - FIFO)", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);

        // Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(240, 248, 255, 0));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 6, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Phone
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("📱 Phone Number:"), gbc);
        gbc.gridx = 1;
        phoneField = new JTextField(20);
        formPanel.add(phoneField, gbc);

        // Load Vehicles Button
        gbc.gridx = 2;
        JButton loadBtn = new JButton("Load Vehicles");
        loadBtn.setBackground(new Color(0, 102, 204, 0));
        loadBtn.setForeground(Color.WHITE);
        loadBtn.setFocusPainted(false);
        loadBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loadBtn.addActionListener(e -> loadVehicles());
        formPanel.add(loadBtn, gbc);

        // Vehicle
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("🚗 Select Vehicle:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        vehicleCombo = new JComboBox<>();
        vehicleCombo.addItem("-- Select Vehicle --");
        formPanel.add(vehicleCombo, gbc);

        // Service
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("🔧 Service:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 1;
        String[] services = {"Full Service", "Body Wash", "Interior Clean", "Oil & Filter Change",
                "Wheel Alignment", "Engine Tune-up", "Vehicle Inspection Report"};
        serviceCombo = new JComboBox<>(services);
        formPanel.add(serviceCombo, gbc);

        // Add Service Button
        gbc.gridx = 2;
        JButton addBtn = new JButton("+ Add");
        addBtn.setBackground(new Color(27, 27, 27, 0));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);
        addBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addBtn.addActionListener(e -> addService());
        formPanel.add(addBtn, gbc);

        // Service ID (Auto-generated, Disabled for editing)
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("🆔 Service ID:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        serviceIdField = new JTextField(20);
        serviceIdField.setEditable(false);  // <-- User cannot edit, auto-generated!
        serviceIdField.setBackground(new Color(230, 230, 230, 0));
        formPanel.add(serviceIdField, gbc);

        // Service List
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 3;
        formPanel.add(new JLabel("📋 Selected Services:"), gbc);
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 3;
        serviceListModel = new DefaultListModel<>();
        serviceList = new JList<>(serviceListModel);
        serviceList.setPreferredSize(new Dimension(400, 80));
        JScrollPane scrollPane = new JScrollPane(serviceList);
        formPanel.add(scrollPane, gbc);

        // Total
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.EAST;
        totalLabel = new JLabel("💰 Total: Rs. 0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        totalLabel.setForeground(new Color(0, 153, 76, 0));
        formPanel.add(totalLabel, gbc);

        // Book Button
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.CENTER;

        JButton bookBtn = new JButton("✅ Confirm Booking");
        bookBtn.setFont(new Font("Arial", Font.BOLD, 16));
        bookBtn.setBackground(new Color(0, 153, 76, 0));
        bookBtn.setForeground(Color.WHITE);
        bookBtn.setFocusPainted(false);
        bookBtn.setPreferredSize(new Dimension(200, 45));
        bookBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        bookBtn.addActionListener(e -> confirmBooking());
        formPanel.add(bookBtn, gbc);

        add(formPanel, BorderLayout.CENTER);

        // ===== Auto-generate initial Service ID =====
        updateServiceIdField();
    }

    private void loadVehicles() {
        String phone = phoneField.getText().trim();

        if (phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Please enter phone number!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Customer customer = station.findCustomerByPhone(phone);
        if (customer == null) {
            JOptionPane.showMessageDialog(this, "❌ Customer not found!\n\nPhone: " + phone + "\nPlease register this customer first.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        vehicleCombo.removeAllItems();
        List<Vehicle> vehicles = station.getVehiclesByPhone(phone);

        if (vehicles.isEmpty()) {
            vehicleCombo.addItem("-- No Vehicles --");
            JOptionPane.showMessageDialog(this, "⚠️ No vehicles found for this customer!\nCustomer: " + customer.name, "Info", JOptionPane.INFORMATION_MESSAGE);
        } else {
            for (Vehicle v : vehicles) {
                vehicleCombo.addItem(v.number + " - " + v.model);
            }
            JOptionPane.showMessageDialog(this, "✅ Loaded " + vehicles.size() + " vehicle(s) for " + customer.name, "Success", JOptionPane.INFORMATION_MESSAGE);
        }
        updateServiceIdField();
    }

    private void addService() {
        String vehicle = (String) vehicleCombo.getSelectedItem();
        String service = (String) serviceCombo.getSelectedItem();

        if (vehicle == null || vehicle.contains("Select") || vehicle.contains("No")) {
            JOptionPane.showMessageDialog(this, "⚠️ Please select a vehicle first!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double price = 5000 + (serviceCombo.getSelectedIndex() * 1500);
        selectedServices.add(service);
        selectedCosts.add(price);
        totalCost += price;

        serviceListModel.addElement(service + " - Rs. " + String.format("%.2f", price));
        updateTotal();
        updateServiceIdField(); // Refresh ID just in case
    }

    private void updateTotal() {
        totalLabel.setText("💰 Total: Rs. " + String.format("%.2f", totalCost));
    }

    // ===== AUTO-GENERATE SERVICE ID =====
    private void updateServiceIdField() {
        int nextId = station.serviceQueue.size() + station.completedServices.size() + 1;
        serviceIdField.setText("S" + String.format("%03d", nextId));
    }

    private void confirmBooking() {
        if (selectedServices.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Please add at least one service!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String phone = phoneField.getText().trim();
        String vehicleStr = (String) vehicleCombo.getSelectedItem();
        String serviceId = serviceIdField.getText().trim();

        Customer customer = station.findCustomerByPhone(phone);
        if (customer == null) {
            JOptionPane.showMessageDialog(this, "❌ Customer not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String vehicleNumber = vehicleStr.split(" - ")[0];
        // Use the auto-generated one

        for (int i = 0; i < selectedServices.size(); i++) {
            String sid = serviceId + "-" + String.format("%02d", (i + 1));
            Service s = new Service(sid, vehicleNumber, selectedServices.get(i), new Date(), selectedCosts.get(i));
            station.serviceQueue.add(s);
            station.undoStack.push("Booked: " + sid);
        }

        JOptionPane.showMessageDialog(this, "✅ " + selectedServices.size() + " service(s) booked successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

        // Reset
        selectedServices.clear();
        selectedCosts.clear();
        totalCost = 0;
        serviceListModel.clear();
        updateTotal();
        updateServiceIdField(); // Generate new ID for next booking
    }
}