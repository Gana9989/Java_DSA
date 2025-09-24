public class linkedList {
    public static void main(String[] args) {
        Node head = new Node(10);
        System.out.println(head.data);
        Node newNode = new Node(20);
        head.next = newNode;
        System.out.println(head.next.data);
    }
    static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
}
