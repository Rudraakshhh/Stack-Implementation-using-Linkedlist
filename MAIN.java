// Stack Implementation Using Singly Linked List
class Node {
    int data;
    Node next;

    Node(int data) {
        super();
        this.data = data;
        this.next = null;
    }
}
class Stack {
    public Stack() {
        super();
        this.top = null;
        this.count = 0;
    }

    private Node top;
    private int count;
    public void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        count++;
        System.out.println(data + " inserted");
    }
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }
        int removed = top.data;
        top = top.next;
        count--;
        return removed;
    }
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return top.data;
    }
    public boolean isEmpty() {
        return top == null;
    }
    public int size() {
        return count;
    }
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        Node current = top;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }

    // Challenge 3: Return a new stack with the elements in reverse order.
    public Stack reverseUsingAnotherStack() {
        Stack reversed = new Stack();
        Node current = top;

        while (current != null) {
            reversed.pushQuietly(current.data);
            current = current.next;
        }
        return reversed;
    }
    void pushQuietly(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        count++;
    }

    // Challenge 4: Find the middle element using slow and fast pointers.
    public int findMiddle() {
        if (isEmpty()) {
            System.out.println("Stack is empty; no middle element");
            return -1;
        }
        Node slow = top;
        Node fast = top;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.data;
    }
}

public class Main {

    // Challenge 1: Reverse a string using the custom Stack.
    public static String reverseString(String input) {
        Stack stack = new Stack();

        for (int i = 0; i < input.length(); i++) {
            stack.pushQuietly(input.charAt(i));
        }
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append((char) stack.pop());
        }
        return reversed.toString();
    }
    // Challenge 2: Check whether a string is a palindrome using Stack.
    public static boolean isPalindrome(String input) {
        Stack stack = new Stack();

        for (int i = 0; i < input.length(); i++) {
            stack.pushQuietly(input.charAt(i));
        }

        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) != (char) stack.pop()) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Stack stack = new Stack();

        System.out.println("=== Basic Stack Operations ===");
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.print("Stack: ");
        stack.display();

        System.out.println("Peek: " + stack.peek());
        System.out.println("Popped: " + stack.pop());

        System.out.print("Stack after pop: ");
        stack.display();

        System.out.println("Size: " + stack.size());
        System.out.println("Is empty? " + stack.isEmpty());

        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Is empty? " + stack.isEmpty());

        // Edge case: popping from an empty stack.
        stack.pop();

        // Edge case: peeking and displaying an empty stack.
        stack.peek();
        stack.display();

        System.out.println("\n=== Additional Challenges ===");
        String word = "level";
        System.out.println("Reverse of hello: " + reverseString("hello"));
        System.out.println(word + " is palindrome ? " + isPalindrome(word));
        System.out.println("java is palindrome ? " + isPalindrome("java"));

        Stack original = new Stack();
        original.push(1);
        original.push(2);
        original.push(3);

        Stack reversed = original.reverseUsingAnotherStack();
        System.out.print("Original stack: ");
        original.display();
        System.out.print("Reversed stack: ");
        reversed.display();

        System.out.println("Middle of original stack: " + original.findMiddle());
    }
}
