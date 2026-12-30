package models;

public class Customer {
    private String name;
    private int customerId;
    private String phone;

    public Customer(String name, int customerId, String phone) {
        this.name = name;
        this.customerId = customerId;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }


}
