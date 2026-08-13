package servicecenter.ui;

import servicecenter.manager.ServiceStation;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private ServiceStation station;
    private CardLayout cardLayout;
    private JPanel mainPanel;

    public MainFrame() {
        station = new ServiceStation();
        setTitle("AutoCare Service Center");
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(new Color(240, 248, 255));

        // Add all panels
        mainPanel.add(new HomePanel(this), "HOME");
        mainPanel.add(new RegisterVehiclePanel(this, station), "REGISTER");
        mainPanel.add(new BookServicePanel(this, station), "BOOK");
        mainPanel.add(new ProcessServicePanel(this, station), "PROCESS");
        mainPanel.add(new ViewServicesPanel(this, station), "VIEW");
        mainPanel.add(new GenerateBillPanel(this, station), "BILL");
        mainPanel.add(new ViewCustomersPanel(this, station), "CUSTOMERS");

        add(mainPanel);
        cardLayout.show(mainPanel, "HOME");
        setVisible(true);
    }

    public void showPanel(String panelName) {
        cardLayout.show(mainPanel, panelName);
    }

    public ServiceStation getStation() {
        return station;
    }
}