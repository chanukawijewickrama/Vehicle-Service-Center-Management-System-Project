package servicecenter;

import servicecenter.manager.ServiceStation;
import servicecenter.ui.MainFrame;

//Main Test
public class Main {
    public static void main(String[] args) {
        /*
        ServiceStation station = new ServiceStation();
        station.displayMenu(); */
        javax.swing.SwingUtilities.invokeLater(() -> new MainFrame());
    }
}