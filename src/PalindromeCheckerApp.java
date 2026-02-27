public class UseCase3PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("Welcome to the Palindrome Checker App");
        System.out.println("Application Version: 1.0.0");
        System.out.println("-------------------------------------");

        String original = "madam";
        String reversed = "";

        // Loop to iterate through the string in reverse order
        for (int i = original.length() - 1; i >= 0; i--) {
            // String concatenation: creates a new String object in each iteration
            reversed += original.charAt(i);
        }

        // Content comparison using the equals() method
        if (original.equals(reversed)) {
            System.out.println("The original string: " + original);
            System.out.println("The reversed string: " + reversed);
            System.out.println("Result: It is a Palindrome.");
        } else {
            System.out.println("The original string: " + original);
            System.out.println("The reversed string: " + reversed);
            System.out.println("Result: It is NOT a Palindrome.");
        }

        System.out.println("-------------------------------------");
    }
}