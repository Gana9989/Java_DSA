public class addInMiddle {
    public static int lengthLL(Node head) {
        if (head == null) {
            return 0;
        }
        Node temp = head;
        int count = 0;
        while (temp != null) {
            temp = temp.next;
            count++;
        }
        return count;
    }

    public static void addInMiddle(Node head, int half) {
        if (half == 0) {
            return;
        }
        Node temp = head;
        int c = 0;
        while (temp != null) {
            temp = temp.next;
            c++;
            if (c + 1 == half) {
                Node newNode = new Node(50);
                newNode.next = temp.next;
                temp.next = newNode;
            }
        }
        printLL(head);

    }
    
    public static void printLL(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    
    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);

        // length of LL
        int len = lengthLL(head);
        System.out.println("length: " + len);
        int half = len / 2;
        System.out.println("half: " + half);
        addInMiddle(head, half);
    }
}
    
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
