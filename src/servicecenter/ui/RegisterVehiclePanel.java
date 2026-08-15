package servicecenter.ui;

import servicecenter.manager.ServiceStation;
import servicecenter.model.Customer;
import servicecenter.model.Vehicle;

import javax.swing.*;
import java.awt.*;

public class RegisterVehiclePanel extends JPanel {
    private MainFrame frame;
    private ServiceStation station;

    private JTextField numberField, phoneField, nameField, addressField, modelField, engineField;
    private JComboBox<String> typeCombo, fuelCombo;

    public RegisterVehiclePanel(MainFrame frame, ServiceStation station) {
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

        JLabel title = new JLabel("🚗 Register Vehicle", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);

        // Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(240, 248, 255));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String[] labels = {"Vehicle Number:", "Phone Number:", "Customer Name:", "Address:", "Model:", "Engine Capacity:"};
        JTextField[] fields = {numberField = new JTextField(20), phoneField = new JTextField(20),
                nameField = new JTextField(20), addressField = new JTextField(20),
                modelField = new JTextField(20), engineField = new JTextField(20)};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i;
            formPanel.add(new JLabel(labels[i]), gbc);
            gbc.gridx = 1;
            formPanel.add(fields[i], gbc);
        }

        // Type
        gbc.gridx = 0;
        gbc.gridy = labels.length;
        formPanel.add(new JLabel("Vehicle Type:"), gbc);
        typeCombo = new JComboBox<>(new String[]{"Car", "Van", "Bus", "Lorry", "Cab", "SUV"});
        gbc.gridx = 1;
        formPanel.add(typeCombo, gbc);

        // Fuel
        gbc.gridx = 0;
        gbc.gridy = labels.length + 1;
        formPanel.add(new JLabel("Fuel Type:"), gbc);
        fuelCombo = new JComboBox<>(new String[]{"Petrol", "Diesel"});
        gbc.gridx = 1;
        formPanel.add(fuelCombo, gbc);

        // Register Button
        gbc.gridx = 0;
        gbc.gridy = labels.length + 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        JButton registerBtn = new JButton("✅ Register Vehicle");
        registerBtn.setFont(new Font("Arial", Font.BOLD, 16));
        registerBtn.setBackground(new Color(0, 153, 76));
        registerBtn.setForeground(Color.WHITE);
        registerBtn.setFocusPainted(false);
        registerBtn.setPreferredSize(new Dimension(200, 45));
        registerBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerBtn.addActionListener(e -> registerVehicle());
        formPanel.add(registerBtn, gbc);

        add(formPanel, BorderLayout.CENTER);
    }

    // ===== FIXED: registerVehicle() =====
    private void registerVehicle() {
        String number = numberField.getText().trim();
        String phone = phoneField.getText().trim();  // <-- TRIM කරන්න!
        String name = nameField.getText().trim();
        String address = addressField.getText().trim();
        String model = modelField.getText().trim();
        String engine = engineField.getText().trim();

        // Validation
        if (number.isEmpty() || phone.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Check if vehicle exists
        if (station.vehicles.search(number) != null) {
            JOptionPane.showMessageDialog(this, "Vehicle already exists!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ===== FIX: Customer Register කරන කොටස =====
        Customer customer = station.findCustomerByPhone(phone);
        if (customer == null) {
            // New customer - add to list (Address included)
            station.customers.add(new Customer(name, phone, address));
            station.customerPhoneSet.add(phone);
            System.out.println("✅ New Customer Registered: " + name + " (" + phone + ")"); // Debug
        } else {
            System.out.println("✅ Existing Customer Found: " + customer.name);
        }

        String type = (String) typeCombo.getSelectedItem();
        String fuel = (String) fuelCombo.getSelectedItem();

        Vehicle v = new Vehicle(number, type, model, engine, fuel, name, phone);

        // Add to all data structures
        station.vehicles.add(v);
        station.bst.insert(v);
        station.avl.insert(v);
        station.hashTable.put(v);
        station.undoStack.push("Registered: " + number);

        JOptionPane.showMessageDialog(this, "✅ Vehicle Registered Successfully!\nCustomer: " + name + "\nVehicle: " + number, "Success", JOptionPane.INFORMATION_MESSAGE);
        clearFields();
    }

    private void clearFields() {
        numberField.setText("");
        phoneField.setText("");
        nameField.setText("");
        addressField.setText("");
        modelField.setText("");
        engineField.setText("");
    }
}