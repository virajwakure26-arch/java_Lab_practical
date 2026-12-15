
import java.util.Scanner;

public class Q5 {

    static class Node {
        int val;
        Node next;
        Node prev;

        Node(int val) {
            this.val = val;
        }
    }

    static Node reverse(Node head) {

        Node temp = head;
        Node newHead = null;

        while (temp != null) {

            // Swap next and prev
            Node t = temp.next;
            temp.next = temp.prev;
            temp.prev = t;

            // Update new head
            newHead = temp;

            // Move to the next original node
            temp = temp.prev;
        }

        return newHead;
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

        head = reverse(head);

        System.out.println("Reversed List:");
        printList(head);

        sc.close();
    }
}
