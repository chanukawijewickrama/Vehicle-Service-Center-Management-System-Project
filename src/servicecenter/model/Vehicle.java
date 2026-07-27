package servicecenter.model;

public class Vehicle {
    public String number;
    public String type;          // Car, Van, Bus, Lorry, Cab, SUV
    public String model;
    public String engineCapacity;  // Engine Number වෙනුවට Engine Capacity
    public String fuelType;        // Petrol / Diesel
    public String ownerName;
    String ownerPhone;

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