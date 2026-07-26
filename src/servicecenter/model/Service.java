package servicecenter.model;

import java.util.Date;

public class Service {
    String id;
    String vehicleNumber;
    String type;
    Date date;
    double cost;
    boolean completed;

    public Service(String id, String vehicleNumber, String type, Date date, double cost) {
        this.id = id;
        this.vehicleNumber = vehicleNumber;
        this.type = type;
        this.date = date;
        this.cost = cost;
        this.completed = false;
    }

    public String toString() {
        return id + " | " + vehicleNumber + " | " + type + " | Rs." + cost;
    }
}