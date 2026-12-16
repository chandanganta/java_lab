import java.util.Scanner;

public class Main {
    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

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

        int x = sc.nextInt();
        int y = sc.nextInt();

        Node newHead = new Node(x);
        newHead.next = head;

        if (head != null) {
            head.prev = newHead;
        } else {
            tail = newHead;
        }
        head = newHead;

        Node newTail = new Node(y);
        if (tail == null) {
            head = newTail;
            tail = newTail;
        } else {
            tail.next = newTail;
            newTail.prev = tail;
            tail = newTail;
        }

        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null) {
                System.out.print(" ");
            }
            temp = temp.next;
        }
        System.out.println();

        temp = tail;
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.prev != null) {
                System.out.print(" ");
            }
            temp = temp.prev;
        }
        System.out.println();

        sc.close();
    }
}
