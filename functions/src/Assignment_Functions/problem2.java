//Program to check weather the given number is even or odd
package Assignment_Functions;

public class problem2 {
    public static void evenOrOdd (int n) {
        if (n % 2 == 0) {
            System.out.println("Given n: " + n + " is even");
        } else {
            System.out.println("Given n: " + n + " is odd");
        }
    }
    public static void main(String[] args) {
        evenOrOdd(5);
        evenOrOdd(4);

    }
}
