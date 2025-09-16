// BankAccount.java
class BankAccount {
    // Attributes
    String accountHolder;
    String accountNumber;
    double balance;

    // Constructor
    BankAccount(String accountHolder, String accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Method to deposit money
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " deposited successfully.");
        } else {
            System.out.println("Deposit amount must be greater than 0.");
        }
    }

    // Method to withdraw money (only if sufficient balance exists)
    void withdraw(double amount) {
        if (amount > 0) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println("₹" + amount + " withdrawn successfully.");
            } else {
                System.out.println("Insufficient balance! Withdrawal failed.");
            }
        } else {
            System.out.println("Withdrawal amount must be greater than 0.");
        }
    }

    // Method to display current balance
    void displayBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: ₹" + balance);
    }
}

// Main class
public class BankAccountTest {
    public static void main(String[] args) {
        // Creating a BankAccount object
        BankAccount account1 = new BankAccount("Sneha", "ACC12345", 10000.0);

        // Display initial balance
        account1.displayBalance();
        System.out.println("-----");

        // Deposit money
        account1.deposit(5000.0);
        account1.displayBalance();
        System.out.println("------");

        // Withdraw money
        account1.withdraw(3000.0);
        account1.displayBalance();
        System.out.println("-------");

        // Try withdrawing more than balance
        account1.withdraw(20000.0);
        account1.displayBalance();
    }
}