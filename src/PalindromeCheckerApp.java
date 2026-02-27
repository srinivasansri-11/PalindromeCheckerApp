public class UseCase9PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("Welcome to the Palindrome Checker App");
        System.out.println("Application Version: 1.0.0");
        System.out.println("-------------------------------------");

        String original = "madam";

        System.out.println("Checking string: " + original);

        if (isPalindrome(original, 0, original.length() - 1)) {
            System.out.println("Result: It is a Palindrome.");
        } else {
            System.out.println("Result: It is NOT a Palindrome.");
        }

        System.out.println("-------------------------------------");
    }

    /**
     * Recursive method to check if a string is a palindrome.
     * Uses pointers to avoid creating new string objects in memory.
     */
    public static boolean isPalindrome(String str, int start, int end) {
        // Base Condition: If pointers cross or meet, all characters matched
        if (start >= end) {
            return true;
        }

        // Check if characters at current pointers match
        if (str.charAt(start) != str.charAt(end)) {
            return false;
        }

        // Recursive Call: Move inward
        return isPalindrome(str, start + 1, end - 1);
    }
}