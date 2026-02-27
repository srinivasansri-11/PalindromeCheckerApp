public class UseCase10PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("Welcome to the Palindrome Checker App");
        System.out.println("Application Version: 1.0.0");
        System.out.println("-------------------------------------");

        String input = "A man a plan a canal Panama";

        // Step 1: Preprocessing (Normalization)
        // Convert to lowercase and remove all non-alphanumeric characters using Regex
        String cleaned = input.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");

        System.out.println("Original Input: " + input);
        System.out.println("Normalized String: " + cleaned);

        // Step 2: Palindrome Logic (Two-Pointer approach for efficiency)
        if (checkPalindrome(cleaned)) {
            System.out.println("Result: It is a Palindrome (ignoring case and spaces).");
        } else {
            System.out.println("Result: It is NOT a Palindrome.");
        }

        System.out.println("-------------------------------------");
    }

    private static boolean checkPalindrome(String str) {
        int start = 0;
        int end = str.length() - 1;

        while (start < end) {
            if (str.charAt(start) != str.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}