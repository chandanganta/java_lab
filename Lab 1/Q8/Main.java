import java.util.*;

class Node {
    int data;
    Node prev;
    Node next;

    Node(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        // Create the doubly linked list
        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();
            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        // Check whether the list is a palindrome
        Node left = head;
        Node right = tail;
        boolean isPalindrome = true;

        while (left != null && right != null
                && left != right && left.prev != right) {

            if (left.data != right.data) {
                isPalindrome = false;
                break;
            }

            left = left.next;
            right = right.prev;
        }

        if (isPalindrome) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        sc.close();
    }
}