import java.util.*;

public class UseCase13PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("Welcome to the Palindrome Checker App");
        System.out.println("Application Version: 1.0.0");
        System.out.println("-------------------------------------");

        String testData = "madamimadam"; // A longer string yields better benchmarks

        // 1. Measure String Reversal (UC3 approach)
        long start1 = System.nanoTime();
        checkByReversal(testData);
        long end1 = System.nanoTime();

        // 2. Measure Stack Approach (UC5 approach)
        long start2 = System.nanoTime();
        checkByStack(testData);
        long end2 = System.nanoTime();

        // 3. Measure Two-Pointer Approach (UC4 approach)
        long start3 = System.nanoTime();
        checkByTwoPointer(testData);
        long end3 = System.nanoTime();

        // Displaying Results
        System.out.println("Performance Comparison (in nanoseconds):");
        System.out.println("1. String Reversal:  " + (end1 - start1) + " ns");
        System.out.println("2. Stack-Based:     " + (end2 - start2) + " ns");
        System.out.println("3. Two-Pointer:      " + (end3 - start3) + " ns");
        System.out.println("-------------------------------------");
    }

    private static boolean checkByReversal(String s) {
        String reversed = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            reversed += s.charAt(i);
        }
        return s.equals(reversed);
    }

    private static boolean checkByStack(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) stack.push(c);
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) sb.append(stack.pop());
        return s.equals(sb.toString());
    }

    private static boolean checkByTwoPointer(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) return false;
        }
        return true;
    }
}