import java.util.Scanner;

public class Conditional_statements3 {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        n = sc.nextInt();

        if (n % 2 == 0 || n == 0) {
            System.out.println("n is even");
        } else {
            System.out.println("n is odd");
        }
        sc.close();
    }
}