class Node {
    char data;
    Node next;

    Node(char data) {
        this.data = data;
        this.next = null;
    }
}

public class UseCase8PalindromeCheckerApp {

    public static void main(String[] args) {
        System.out.println("Welcome to the Palindrome Checker App");
        System.out.println("Application Version: 1.0.0");
        System.out.println("-------------------------------------");

        String original = "madam";
        Node head = createLinkedList(original);

        if (isPalindrome(head)) {
            System.out.println("Checking string: " + original);
            System.out.println("Result: It is a Palindrome.");
        } else {
            System.out.println("Checking string: " + original);
            System.out.println("Result: It is NOT a Palindrome.");
        }
        System.out.println("-------------------------------------");
    }

    private static Node createLinkedList(String s) {
        if (s.isEmpty()) return null;
        Node head = new Node(s.charAt(0));
        Node current = head;
        for (int i = 1; i < s.length(); i++) {
            current.next = new Node(s.charAt(i));
            current = current.next;
        }
        return head;
    }

    private static boolean isPalindrome(Node head) {
        if (head == null || head.next == null) return true;

        // Step 1: Find the middle using Fast and Slow pointers
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Reverse the second half of the list
        Node secondHalf = reverseList(slow);
        Node firstHalf = head;

        // Step 3: Compare characters
        Node temp = secondHalf; // Keep track to restore list if needed
        while (secondHalf != null) {
            if (firstHalf.data != secondHalf.data) {
                return false;
            }
            firstHalf = firstHalf.next;
            secondHalf = secondHalf.next;
        }
        return true;
    }

    private static Node reverseList(Node head) {
        Node prev = null;
        Node current = head;
        while (current != null) {
            Node nextNode = current.next;
            current.next = prev;
            prev = current;
            current = nextNode;
        }
        return prev;
    }
}