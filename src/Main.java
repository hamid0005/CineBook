import models.Customer;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to CineBook");
        Customer customer1 = new Customer("Ali Ahmed", 101, "03001234567");
        System.out.println("Customer Name: " + customer1.getName());
        System.out.println("Customer ID: " + customer1.getCustomerId());
        System.out.println("Phone: " + customer1.getPhone());
        customer1.setName("Ahmed Ali");
        customer1.setPhone("03111234567");
        System.out.println("\nUpdated Customer Details:");
        System.out.println("Updated Name: " + customer1.getName());
        System.out.println("Updated Phone: " + customer1.getPhone());
    }
}