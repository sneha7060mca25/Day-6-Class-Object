// Book.java
class Book {
    // Attributes
    String title;
    String author;
    double price;

    // Constructor
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Method to display book details
    void displayDetails() {
        System.out.println("Book Details:");
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: $" + price);
    }
}

// Main class
public class BookTest {
    public static void main(String[] args) {
        // Creating Book object
        Book b1 = new Book("The Alchemist", "Paulo Coelho", 499.50);

        // Display book details
        b1.displayDetails();
    }
}