package servicecenter.model;

public class Customer {
    String id;
    String name;
    String phone;
    String address;

    public Customer(String id, String name, String phone, String address) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.address = address;
    }

    public String toString() {
        return id + " | " + name + " | " + phone;
    }
}