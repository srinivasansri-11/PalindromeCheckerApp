import java.util.Stack;

public class UseCase5PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("Welcome to the Palindrome Checker App");
        System.out.println("Application Version: 1.0.0");
        System.out.println("-------------------------------------");

        String original = "madam";
        Stack<Character> stack = new Stack<>();

        // Push all characters of the string into the stack
        for (int i = 0; i < original.length(); i++) {
            stack.push(original.charAt(i));
        }

        String reversed = "";

        // Pop characters from the stack to build the reversed string
        while (!stack.isEmpty()) {
            reversed += stack.pop();
        }

        System.out.println("Original String: " + original);
        System.out.println("Reversed String: " + reversed);

        // Compare content
        if (original.equals(reversed)) {
            System.out.println("Result: It is a Palindrome.");
        } else {
            System.out.println("Result: It is NOT a Palindrome.");
        }

        System.out.println("-------------------------------------");
    }
}