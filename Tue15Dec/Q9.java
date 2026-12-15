
import java.util.Scanner;

public class Q9 {

    static class Node {
        int val;
        Node next;
        Node prev;

        Node(int val) {
            this.val = val;
        }
    }

    static boolean findPair(Node head, int target) {

        Node left = head;
        Node right = head;

        // Find the last node
        while (right != null && right.next != null) {
            right = right.next;
        }

        // Two pointer approach
        while (left != null && right != null && left != right && right.next != left) {

            int sum = left.val + right.val;

            if (sum == target) {
                System.out.println("Pair found: " + left.val + " + " + right.val);
                return true;
            }

            else if (sum < target) {
                left = left.next;
            }

            else {
                right = right.prev;
            }
        }

        return false;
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

        // Create sorted Doubly Linked List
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

        System.out.println("Doubly Linked List:");
        printList(head);

        System.out.print("Enter target sum: ");
        int target = sc.nextInt();

        boolean result = findPair(head, target);

        if (result) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }

        sc.close();
    }
}
