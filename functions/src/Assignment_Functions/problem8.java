//Print sum of first n natural numbers
package Assignment_Functions;

public class problem8 {
    public static void printSum (int n, int sum) {
        if (n == 0) {
            System.out.println("Sum of n digit number is: " + sum);
            return;
        }

        sum += n;
        printSum(n - 1, sum);
    }
    public static void main(String[] args) {
        printSum(5,0);
    }
}
