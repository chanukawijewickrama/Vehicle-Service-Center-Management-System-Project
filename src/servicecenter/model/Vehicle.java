package servicecenter.model;

public class Vehicle {
    public String number;
    String type;
    public String model;
    String engineNo;
    public String ownerName;
    String ownerPhone;

    public Vehicle(String number, String type, String model, String engineNo,
                   String ownerName, String ownerPhone) {
        this.number = number;
        this.type = type;
        this.model = model;
        this.engineNo = engineNo;
        this.ownerName = ownerName;
        this.ownerPhone = ownerPhone;
    }

    public String toString() {
        return number + " | " + type + " | " + model + " | " + ownerName;
    }
}