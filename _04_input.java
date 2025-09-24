import java.util.Scanner;
public class _04_input {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of n: ");
        n = sc.nextInt();
        System.out.println("n value is: " + n);

        sc.close();
    }
}
