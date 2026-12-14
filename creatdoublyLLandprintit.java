public class creatdoublyLLandprintit {

    static class Node {
        int val;
        Node next;
        Node prev;
    }

      static void printForword(Node head){
        Node temp = head;
         while(temp!=null){
          System.out.print(temp.val + " <-> ");
          temp = temp.next;
         }
         System.out.println("null");
      }
      
      static void printbackword(Node tail){
        Node temp = tail;
        while (temp != null) {
          System.out.print(temp.val);
          if (temp.prev != null) {
            System.out.print(" <-> ");
          }
          temp = temp.prev;
        }
        System.out.println();
      }

    public static void main(String[] args) {
        Node head = null;
        Node tail = null;

        for (int i = 1; i <= 5; i++) {
            Node newNode = new Node();
            newNode.val = i * 10;
            newNode.next = null;
            newNode.prev = tail;

            if (head == null) {
                head = newNode;
            } else {
                tail.next = newNode;
            }

            tail = newNode;
        }

        printForword(head);
        printbackword(tail);
    }
}

