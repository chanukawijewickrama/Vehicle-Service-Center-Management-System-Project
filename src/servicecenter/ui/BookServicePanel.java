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

    private JTextField phoneField;
    private JTextField serviceIdField;
    private JComboBox<String> vehicleCombo;
    private JComboBox<String> serviceCombo;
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
        setBackground(new Color(240, 248, 255)); // Light blue background

        // ===== HEADER =====
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(0, 102, 204)); // Solid blue
        header.setPreferredSize(new Dimension(850, 60));

        JButton backBtn = new JButton("← Back");
        backBtn.setFont(new Font("Arial", Font.BOLD, 14));
        backBtn.setBackground(Color.WHITE);
        backBtn.setForeground(new Color(0, 102, 204));
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(e -> frame.showPanel("HOME"));
        header.add(backBtn, BorderLayout.WEST);

        JLabel title = new JLabel("🔧 Book Service (Queue - FIFO)", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);

        // ===== FORM PANEL =====
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(240, 248, 255));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 6, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- Phone ---
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("📱 Phone Number:"), gbc);
        gbc.gridx = 1;
        phoneField = new JTextField(20);
        phoneField.setBackground(Color.WHITE);
        formPanel.add(phoneField, gbc);

        // Load Vehicles Button
        gbc.gridx = 2;
        JButton loadBtn = new JButton("Load Vehicles");
        loadBtn.setBackground(new Color(0, 102, 204));
        loadBtn.setForeground(Color.WHITE);
        loadBtn.setFocusPainted(false);
        loadBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loadBtn.addActionListener(e -> loadVehicles());
        formPanel.add(loadBtn, gbc);

        // --- Vehicle ---
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("🚗 Select Vehicle:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        vehicleCombo = new JComboBox<>();
        vehicleCombo.setBackground(Color.WHITE);
        vehicleCombo.addItem("-- Select Vehicle --");
        formPanel.add(vehicleCombo, gbc);

        // --- Service ---
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("🔧 Service:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 1;
        String[] services = {"Full Service", "Body Wash", "Interior Clean", "Oil & Filter Change",
                "Wheel Alignment", "Engine Tune-up", "Vehicle Inspection Report"};
        serviceCombo = new JComboBox<>(services);
        serviceCombo.setBackground(Color.WHITE);
        formPanel.add(serviceCombo, gbc);

        // Add Service Button
        gbc.gridx = 2;
        JButton addBtn = new JButton("+ Add");
        addBtn.setBackground(new Color(0, 153, 76));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);
        addBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addBtn.addActionListener(e -> addService());
        formPanel.add(addBtn, gbc);

        // --- Service ID (Auto-generated) ---
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("🆔 Service ID:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        serviceIdField = new JTextField(20);
        serviceIdField.setEditable(false);
        serviceIdField.setBackground(new Color(230, 230, 230));
        serviceIdField.setForeground(Color.BLACK);
        formPanel.add(serviceIdField, gbc);

        // --- Selected Services List ---
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 3;
        formPanel.add(new JLabel("📋 Selected Services:"), gbc);
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 3;
        serviceListModel = new DefaultListModel<>();
        serviceList = new JList<>(serviceListModel);
        serviceList.setBackground(Color.WHITE);
        serviceList.setPreferredSize(new Dimension(400, 80));
        JScrollPane scrollPane = new JScrollPane(serviceList);
        formPanel.add(scrollPane, gbc);

        // --- Total ---
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.EAST;
        totalLabel = new JLabel("💰 Total: Rs. 0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        totalLabel.setForeground(new Color(0, 153, 76));
        formPanel.add(totalLabel, gbc);

        // --- Confirm Button ---
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 3;
        gbc.anchor = GridBagConstraints.CENTER;

        JButton bookBtn = new JButton("✅ Confirm Booking");
        bookBtn.setFont(new Font("Arial", Font.BOLD, 16));
        bookBtn.setBackground(new Color(0, 153, 76));
        bookBtn.setForeground(Color.WHITE);
        bookBtn.setFocusPainted(false);
        bookBtn.setPreferredSize(new Dimension(200, 45));
        bookBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        bookBtn.addActionListener(e -> confirmBooking());
        formPanel.add(bookBtn, gbc);

        add(formPanel, BorderLayout.CENTER);

        // Auto-generate Service ID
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
        Object selectedVehicleObj = vehicleCombo.getSelectedItem();
        String vehicle = (selectedVehicleObj != null) ? selectedVehicleObj.toString() : null;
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
        updateServiceIdField();
    }

    private void updateTotal() {
        totalLabel.setText("💰 Total: Rs. " + String.format("%.2f", totalCost));
    }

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
        Object selectedVehicleObj = vehicleCombo.getSelectedItem();
        if (selectedVehicleObj == null) {
            JOptionPane.showMessageDialog(this, "⚠️ Please select a vehicle!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String vehicleStr = selectedVehicleObj.toString();
        String serviceId = serviceIdField.getText().trim();

        Customer customer = station.findCustomerByPhone(phone);
        if (customer == null) {
            JOptionPane.showMessageDialog(this, "❌ Customer not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Extract vehicle number safely
        String vehicleNumber;
        if (vehicleStr.contains(" - ")) {
            vehicleNumber = vehicleStr.split(" - ")[0];
        } else {
            vehicleNumber = vehicleStr;
        }

        for (int i = 0; i < selectedServices.size(); i++) {
            String sid = serviceId + "-" + String.format("%02d", (i + 1));
            Service s = new Service(sid, vehicleNumber, selectedServices.get(i), new Date(), selectedCosts.get(i));
            station.serviceQueue.add(s);
            station.undoStack.push("Booked: " + sid);
        }

        JOptionPane.showMessageDialog(this, "✅ " + selectedServices.size() + " service(s) booked successfully!\nCustomer: " + customer.name + "\nVehicle: " + vehicleNumber, "Success", JOptionPane.INFORMATION_MESSAGE);

        // Reset
        selectedServices.clear();
        selectedCosts.clear();
        totalCost = 0;
        serviceListModel.clear();
        updateTotal();
        updateServiceIdField();
    }
}