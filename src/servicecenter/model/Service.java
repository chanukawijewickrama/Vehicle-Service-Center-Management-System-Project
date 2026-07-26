package servicecenter.model;

import java.util.Date;

public class Service {
    private String id;
    private String vehicleNumber;
    private String type;
    private Date date;
    private double cost;
    private boolean completed;

    public Service(String id, String vehicleNumber, String type, Date date, double cost) {
        this.id = id;
        this.vehicleNumber = vehicleNumber;
        this.type = type;
        this.date = date;
        this.cost = cost;
        this.completed = false;
    }

    // ===== Getters =====
    public String getServiceId() { return id; }
    public String getVehicleNumber() { return vehicleNumber; }
    public String getServiceType() { return type; }
    public Date getServiceDate() { return date; }
    public double getCost() { return cost; }
    public boolean isCompleted() { return completed; }

    // ===== Setters =====
    public void setServiceId(String id) { this.id = id; }
    public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }
    public void setServiceType(String type) { this.type = type; }
    public void setServiceDate(Date date) { this.date = date; }
    public void setCost(double cost) { this.cost = cost; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    public String toString() {
        return id + " | " + vehicleNumber + " | " + type + " | Rs." + cost;
    }
}