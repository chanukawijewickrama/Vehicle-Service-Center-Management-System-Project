package servicecenter.model;

public class Vehicle {
    public String number;
    public String type;
    public String model;
    public String engineCapacity;
    public String fuelType;
    public String ownerName;
    public String ownerPhone;

    public Vehicle(String number, String type, String model, String engineCapacity,
                   String fuelType, String ownerName, String ownerPhone) {
        this.number = number;
        this.type = type;
        this.model = model;
        this.engineCapacity = engineCapacity;
        this.fuelType = fuelType;
        this.ownerName = ownerName;
        this.ownerPhone = ownerPhone;
    }

    public String toString() {
        return number + " | " + type + " | " + model + " | " + engineCapacity + " | " + fuelType + " | " + ownerName;
    }
}