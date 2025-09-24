public class addLastInLL {

    public static void printLL(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
    
        Node head = new Node(10);
        // System.out.println(head.data);
        Node newNode = new Node(20);
        head.next = newNode;
        // System.out.println(head.next.data);
        
        newNode.next = new Node(30);
        newNode.next.next = new Node(40);

        printLL(head);
    }
}

class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}
