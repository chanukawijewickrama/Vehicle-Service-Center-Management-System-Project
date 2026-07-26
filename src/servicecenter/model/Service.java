package servicecenter.model;

import java.util.Date;

public class Service {
    private String serviceId;
    private String vehicleNumber;
    private String serviceType;
    private Date serviceDate;
    private double cost;

    // Default Constructor
    public Service() {}

    // Parameterized Constructor
    public Service(String serviceId, String vehicleNumber, String serviceType,
                   Date serviceDate, double cost) {
        this.serviceId = serviceId;
        this.vehicleNumber = vehicleNumber;
        this.serviceType = serviceType;
        this.serviceDate = serviceDate;
        this.cost = cost;
    }

    // Getters and Setters
    public String getServiceId() { return serviceId; }
    public void setServiceId(String serviceId) { this.serviceId = serviceId; }

    public String getVehicleNumber() { return vehicleNumber; }
    public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }

    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }

    public Date getServiceDate() { return serviceDate; }
    public void setServiceDate(Date serviceDate) { this.serviceDate = serviceDate; }

    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }

    @Override
    public String toString() {
        return "Service{" +
                "serviceId='" + serviceId + '\'' +
                ", vehicleNumber='" + vehicleNumber + '\'' +
                ", serviceType='" + serviceType + '\'' +
                ", serviceDate=" + serviceDate +
                ", cost=" + cost +
                '}';
    }
}