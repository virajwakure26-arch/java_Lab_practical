
import java.util.Scanner;

public class Q3 {

    static class Node {
        int val;
        Node next;
        Node prev;

        Node(int val) {
            this.val = val;
        }
    }

    static Node insertAfterPosition(Node head, int position, int value) {

        Node temp = head;
        

        // Reach the given position
        for (int i = 1; i < position && temp != null; i++) {
            temp = temp.next;
        }

        // Check position
        if (temp == null) {
            System.out.println("Invalid Position");
            return head;
        }

        Node newNode = new Node(value);

        newNode.next = temp.next;
        newNode.prev = temp;

        if (temp.next != null) {
            temp.next.prev = newNode;
        }

        temp.next = newNode;

        return head;
    }

    static void printList(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " <-> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Node head = null;
        Node tail = null;

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        // Create Doubly Linked List
        for (int i = 1; i <= n; i++) {

            System.out.print("Enter value: ");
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

        System.out.println("Original List:");
        printList(head);

        System.out.print("Enter position: ");
        int position = sc.nextInt();

        System.out.print("Enter value to insert: ");
        int value = sc.nextInt();

        head = insertAfterPosition(head, position, value);

        System.out.println("Updated List:");
        printList(head);

        sc.close();
    }
}
