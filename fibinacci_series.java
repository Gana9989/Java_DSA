import java.util.Scanner;

public class fibinacci_series {
    public static void main(String[] args) {
        int n; // number of terms

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of terms: ");
        n = sc.nextInt();

        int first = 0, second = 1;

        System.out.print("Fibonacci Series: ");

        for (int i = 1; i <= n; i++) {
            System.out.print(first + " ");  // print current term

            int next = first + second; // calculate next term
            first = second; // shift
            second = next;
        }
        sc.close();
    }
}
