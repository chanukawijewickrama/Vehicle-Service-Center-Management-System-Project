package servicecenter.ui;

import servicecenter.manager.ServiceStation;
import servicecenter.model.Service;
import servicecenter.model.Vehicle;

import javax.swing.*;
import java.awt.*;

public class ProcessServicePanel extends JPanel {
    private MainFrame frame;
    private ServiceStation station;
    private JTextArea outputArea;

    public ProcessServicePanel(MainFrame frame, ServiceStation station) {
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

        JLabel title = new JLabel("⚙️ Process Service", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);

        // Center
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(new Color(240, 248, 255));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // Output Area
        outputArea = new JTextArea();
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        outputArea.setEditable(false);
        outputArea.setBackground(new Color(255, 255, 255));
        outputArea.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setPreferredSize(new Dimension(400, 300));
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnPanel.setBackground(new Color(240, 248, 255));

        JButton processBtn = new JButton("▶ Process Next Service");
        processBtn.setFont(new Font("Arial", Font.BOLD, 16));
        processBtn.setBackground(new Color(0, 153, 76));
        processBtn.setForeground(Color.WHITE);
        processBtn.setFocusPainted(false);
        processBtn.setPreferredSize(new Dimension(220, 45));
        processBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        processBtn.addActionListener(e -> processService());
        btnPanel.add(processBtn);

        JButton refreshBtn = new JButton("🔄 Refresh Queue");
        refreshBtn.setFont(new Font("Arial", Font.BOLD, 14));
        refreshBtn.setBackground(new Color(0, 102, 204));
        refreshBtn.setForeground(Color.WHITE);
        refreshBtn.setFocusPainted(false);
        refreshBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshBtn.addActionListener(e -> showQueue());
        btnPanel.add(refreshBtn);

        centerPanel.add(btnPanel, BorderLayout.SOUTH);

        add(centerPanel, BorderLayout.CENTER);

        // Show initial queue
        showQueue();
    }

    private void processService() {
        if (station.serviceQueue.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No services in queue!", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Service s = station.serviceQueue.remove();
        s.setCompleted(true);
        station.completedServices.add(s);
        station.undoStack.push("Processed: " + s.getServiceId());

        Vehicle v = station.vehicles.search(s.getVehicleNumber());
        String name = (v != null) ? v.ownerName : "Unknown";

        outputArea.append("\n✅ Service Completed!\n");
        outputArea.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
        outputArea.append("  ID     : " + s.getServiceId() + "\n");
        outputArea.append("  Type   : " + s.getServiceType() + "\n");
        outputArea.append("  Cost   : Rs. " + String.format("%.2f", s.getCost()) + "\n");
        outputArea.append("  Vehicle: " + s.getVehicleNumber() + "\n");
        outputArea.append("  Owner  : " + name + "\n");
        outputArea.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
        outputArea.append("  Remaining in Queue: " + station.serviceQueue.size() + "\n\n");

        showQueue();
        JOptionPane.showMessageDialog(this, "✅ Service Completed Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showQueue() {
        outputArea.setText("📋 PENDING SERVICES QUEUE\n");
        outputArea.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");

        if (station.serviceQueue.isEmpty()) {
            outputArea.append("  No services in queue.\n");
        } else {
            Service[] pending = station.serviceQueue.toArray();
            for (int i = 0; i < pending.length; i++) {
                outputArea.append("  " + (i + 1) + ". " + pending[i] + "\n");
            }
            outputArea.append("\n  Total: " + pending.length + " services waiting\n");
        }
        outputArea.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
    }
}