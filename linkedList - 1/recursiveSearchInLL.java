import java.util.Scanner;

public class recursiveSearchInLL {

    public static int RecursiveSearchInLL(Node head, int target, int index) {
        if (head == null) {
            return -1;
        }

        if (head.data == target) {
            return index;
        }

        return RecursiveSearchInLL(head.next, target, index + 1);
    }
    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your target: ");
        int target = sc.nextInt();

        int index = RecursiveSearchInLL(head, target, 0);

        if (index != -1) {
            System.out.println("Target: " + target + " found at index: " + index);
        } else {
            System.out.println("Target: " + target + " not found in the list.");
        }
        sc.close();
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