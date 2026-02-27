class PalindromeService {

    /**
     * Encapsulates the logic to check if a string is a palindrome.
     * This method can be reused by different parts of an application.
     */
    public boolean check(String input) {
        if (input == null) return false;

        // Internal data handling: Normalization
        String cleaned = input.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");

        int start = 0;
        int end = cleaned.length() - 1;

        while (start < end) {
            if (cleaned.charAt(start) != cleaned.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}

public class UseCase11PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("Welcome to the Palindrome Checker App");
        System.out.println("Application Version: 1.0.0");
        System.out.println("-------------------------------------");

        // Object Instantiation: Creating an instance of the service
        PalindromeService service = new PalindromeService();

        String testString = "Racecar";

        // Using the encapsulated method
        boolean result = service.check(testString);

        System.out.println("Input: " + testString);
        System.out.println("Result: " + (result ? "Is a Palindrome" : "Not a Palindrome"));

        System.out.println("-------------------------------------");
    }
}