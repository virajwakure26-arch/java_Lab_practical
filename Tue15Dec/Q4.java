
import java.util.Scanner;

public class Q4 {

    static class Node {
        int val;
        Node next;
        Node prev;

        Node(int val) {
            this.val = val;
        }
    }

    static Node deleteAtPosition(Node head, int position) {

        Node temp = head;
        int count = 1;

        // Check empty list or invalid position
        if (head == null || position < 1) {
            System.out.println("Invalid Position");
            return head;
        }

        // Reach the given position
        while (temp != null && count < position) {
            temp = temp.next;
            count++;
        }

        // Check if position exists
        if (temp == null) {
            System.out.println("Invalid Position");
            return head;
        }

        // If deleting first node
        if (temp.prev == null) {
            head = temp.next;
        } else {
            temp.prev.next = temp.next;
        }

        // Update previous pointer of next node
        if (temp.next != null) {
            temp.next.prev = temp.prev;
        }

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

        System.out.print("Enter position to delete: ");
        int position = sc.nextInt();

        head = deleteAtPosition(head, position);

        System.out.println("Updated List:");
        printList(head);

        sc.close();
    }
}
