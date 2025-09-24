import java.util.Scanner;

public class pattren5 {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n value: ");
        n = sc.nextInt();
        int sp = n - 1;
        int st = 1;

        for (int rows = 1; rows <= n; rows++) {
            for (int col = 1; col <= sp; col++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= st; col++) {
                System.out.print("*");
            }
            sp -= 1;
            st += 2;
            System.out.println();
        }
    }
}
