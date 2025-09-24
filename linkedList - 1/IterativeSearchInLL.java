// Going through each element of the linked list and checking if it matches the target value.

import java.util.Scanner;

public class IterativeSearchInLL {
    public static void IterativeSearchinLL(Node head, int target) {
        Node temp = head;
        int c = 0;
        while (temp != null) {
            if (temp.data == target) {
                System.out.println("Target: " + target + " found at index: " + c);
                return;
            }
            temp = temp.next;
            c++;
        }
        System.out.println("Target: " + target + " not found");
    }
    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter target: ");
        int target = sc.nextInt();

        IterativeSearchinLL(head, target);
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