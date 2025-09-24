import java.util.Scanner;
public class Conditional_statements6 {
    public static void main(String[] args) {
        int n1,n2,n3;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        n1 = sc.nextInt();
        System.out.print("Enter second number: ");
        n2 = sc.nextInt();
        System.out.print("Enter third number: ");
        n3 = sc.nextInt();

        if (n1 >= n2 && n1 >= n3) {
            System.out.println("Largest number is: " + n1);
        } else if (n2 >= n1 && n2 >= n3) {
            System.out.println("Largest number is: " + n2);
        } else {
            System.out.println("Largest number is: " + n3);
        }

        if (n1 <= n2 && n1 <= n3) {
            System.out.println("Smallest number is: " + n1);
        } else if (n2 <= n1 && n2 <= n3) {
            System.out.println("Smallest number is: " + n2);
        } else {
            System.out.println("Smallest number is: " + n3);
        }

        sc.close();
    }
}
