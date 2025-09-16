// Employee.java
class Employee {
    // Attributes
    String name;
    int id;
    double salary;

    // Constructor to initialize attributes
    Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    // Method to display details
    void displayDetails() {
        System.out.println("Employee Details:");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Salary: " + salary);
    }
}

// Main class to run the program
public class EmployeeTest {
    public static void main(String[] args) {
        // Creating Employee object
        Employee emp = new Employee("Alice", 101, 45000.00);

        // Displaying employee details
        emp.displayDetails();
    }
}
