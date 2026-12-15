
import java.util.Scanner;

public class Q8 {

    static class Node {
        int val;
        Node next;
        Node prev;

        Node(int val) {
            this.val = val;
        }
    }

    static boolean isPalindrome(Node head) {

        Node left = head;
        Node right = head;

        int count = 0;

        // Find the last node and count nodes
        while (right.next != null) {
            right = right.next;
            count++;
        }

        count++;

        // Compare first and last nodes
        for (int i = 1; i <= count / 2; i++) {

            if (left.val != right.val) {
                return false;
            }

            left = left.next;
            right = right.prev;
        }

        return true;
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

        System.out.println("Doubly Linked List:");
        printList(head);

        if (isPalindrome(head)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

        sc.close();
    }
}
