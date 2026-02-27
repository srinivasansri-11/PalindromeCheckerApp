import java.util.*;

// 1. Define the Strategy Interface
interface PalindromeStrategy {
    boolean isValid(String input);
}

// 2. Implement a Stack-based Strategy
class StackStrategy implements PalindromeStrategy {
    @Override
    public boolean isValid(String input) {
        Stack<Character> stack = new Stack<>();
        for (char c : input.toCharArray()) {
            stack.push(c);
        }
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }
        return input.equalsIgnoreCase(reversed.toString());
    }
}

// 3. Implement a Two-Pointer Strategy
class TwoPointerStrategy implements PalindromeStrategy {
    @Override
    public boolean isValid(String input) {
        int left = 0, right = input.length() - 1;
        while (left < right) {
            if (Character.toLowerCase(input.charAt(left)) !=
                    Character.toLowerCase(input.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}

// 4. Context Class that uses a strategy
class PalindromeContext {
    private PalindromeStrategy strategy;

    public void setStrategy(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean executeStrategy(String input) {
        return strategy.isValid(input);
    }
}

public class UseCase12PalindromeCheckerApp {
    public static void main(String[] args) {
        System.out.println("Welcome to the Palindrome Checker App");
        System.out.println("Application Version: 1.0.0");
        System.out.println("-------------------------------------");

        String word = "Racecar";
        PalindromeContext context = new PalindromeContext();

        // Dynamically choosing Stack Strategy
        context.setStrategy(new StackStrategy());
        System.out.println("Using Stack Strategy for '" + word + "': " + context.executeStrategy(word));

        // Dynamically switching to Two-Pointer Strategy
        context.setStrategy(new TwoPointerStrategy());
        System.out.println("Using Two-Pointer Strategy for '" + word + "': " + context.executeStrategy(word));

        System.out.println("-------------------------------------");
    }
}