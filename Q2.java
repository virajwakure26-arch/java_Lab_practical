
public class Q2 {

    static class Node {
        int val;
        Node next;
        Node prev;
    }

    // Insert at Beginning
    static Node insertBeginning(Node head, Node newNode) {

        if (head == null) {
            head = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }

        return head;
    }

    // Insert at End
    static Node insertEnd(Node head, Node newNode) {

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
            newNode.prev = temp;
        }

        return head;
    }

    public static void main(String[] args) {

        Node head = null;

        Node n1 = new Node();
        n1.val = 10;
        head = insertBeginning(head, n1);

        Node n2 = new Node();
        n2.val = 20;
        head = insertBeginning(head, n2);

        Node n3 = new Node();
        n3.val = 30;
        head = insertEnd(head, n3);

        Node n4 = new Node();
        n4.val = 40;
        head = insertEnd(head, n4);

        Node temp = head;

           while (temp != null) {
              System.out.print(temp.val + " <-> ");
                   temp = temp.next;
        }

              System.out.println("null");

             
    }
}
