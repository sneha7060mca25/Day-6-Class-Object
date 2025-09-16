// PalindromeChecker.java
class PalindromeChecker {
    // Attribute
    String text;

    // Constructor
    PalindromeChecker(String text) {
        this.text = text;
    }

    // Method to check if text is a palindrome
    boolean isPalindrome() {
        String cleanText = text.replaceAll("\\s+", "").toLowerCase(); // remove spaces, ignore case
        int left = 0, right = cleanText.length() - 1;

        while (left < right) {
            if (cleanText.charAt(left) != cleanText.charAt(right)) {
                return false; // not a palindrome
            }
            left++;
            right--;
        }
        return true;
    }

    // Method to display result
    void displayResult() {
        System.out.println("Text: " + text);
        if (isPalindrome()) {
            System.out.println("Result: The text is a palindrome.");
        } else {
            System.out.println("Result: The text is NOT a palindrome.");
        }
    }
}

// Main class
public class PalindromeTest {
    public static void main(String[] args) {
        // Creating PalindromeChecker objects
        PalindromeChecker p1 = new PalindromeChecker("madam");
        PalindromeChecker p2 = new PalindromeChecker("Hello");

        // Displaying results
        p1.displayResult();
        System.out.println("------");
        p2.displayResult();
    }
}
