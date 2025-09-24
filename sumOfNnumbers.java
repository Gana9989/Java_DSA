// Sum of first n natural numbers
// This program calculates the sum of the first n natural numbers
import java.util.*;

public class sumOfNnumbers {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        n = sc.nextInt();
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        System.out.println("The sum of first " + n + " natural numbers is " + sum);
        sc.close();
    }
}
