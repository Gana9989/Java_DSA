import java.util.Scanner;

public class factorials {
    public static void main(String[] args) {
        int n;
        long fact = 1; // use long to handle large results

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            fact = fact * i; // multiply step by step
        }

        System.out.println("Factorial of " + n + " is: " + fact);
        sc.close();
    }
}
