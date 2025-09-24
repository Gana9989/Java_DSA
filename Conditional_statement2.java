import java.util.Scanner;

public class Conditional_statement2 {
    public static void main(String[] args) {
        int a,b;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of a: ");
        a = sc.nextInt();
        System.out.print("Enter the value of b: ");
        b = sc.nextInt();

        if (a > b) {
            System.out.println("a is greater " + a);
        } else {
            System.out.println("b is greater " + b);
        }
        sc.close();
    }
}
