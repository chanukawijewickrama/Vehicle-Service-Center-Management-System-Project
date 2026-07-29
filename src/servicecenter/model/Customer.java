package servicecenter.model;

public class Customer {
    public String name;
    public String phone;
    public String address;

    //customer constructor
    public Customer(String name, String phone, String address) {
        this.name = name;
        this.phone = phone;
        this.address = address;
    }

    public String toString() {
        return name + " | " + phone + " | " + address;
    }
}