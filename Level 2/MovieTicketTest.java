// MovieTicket.java
class MovieTicket {
    // Attributes
    String movieName;
    String seatNumber;
    double price;

    // Constructor
    MovieTicket(String movieName) {
        this.movieName = movieName;
        this.seatNumber = "Not Booked";
        this.price = 0.0;
    }

    // Method to book a ticket (assign seat and update price)
    void bookTicket(String seatNumber, double price) {
        this.seatNumber = seatNumber;
        this.price = price;
        System.out.println("Ticket booked successfully!");
    }

    // Method to display ticket details
    void displayDetails() {
        System.out.println("Movie Ticket Details:");
        System.out.println("Movie Name: " + movieName);
        System.out.println("Seat Number: " + seatNumber);
        System.out.println("Price: ₹" + price);
    }
}

// Main class
public class MovieTicketTest {
    public static void main(String[] args) {
        // Creating MovieTicket object
        MovieTicket ticket1 = new MovieTicket("Inception");

        // Display details before booking
        ticket1.displayDetails();
        System.out.println("--------");

        // Book the ticket
        ticket1.bookTicket("A12", 250.00);

        // Display details after booking
        ticket1.displayDetails();
    }
}