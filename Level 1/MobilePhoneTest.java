// MobilePhone.java
class MobilePhone {
    // Attributes
    String brand;
    String model;
    double price;

    // Constructor to initialize attributes
    MobilePhone(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    // Method to display phone details
    void displayDetails() {
        System.out.println("Mobile Phone Details:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: ₹" + price);
    }
}

// Main class
public class MobilePhoneTest {
    public static void main(String[] args) {
        // Creating MobilePhone objects
        MobilePhone phone1 = new MobilePhone("Apple", "iPhone 15", 79999.00);
        MobilePhone phone2 = new MobilePhone("Samsung", "Galaxy S23", 69999.00);

        // Display details for each phone
        phone1.displayDetails();
        System.out.println("---");
        phone2.displayDetails();
    }
}