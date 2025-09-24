import java.util.Scanner;

public class prob1_on_input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a,b,c;
        System.out.print("Enter the bvalue of a: ");
        a = sc.nextInt();
        System.out.print("Enter the bvalue of b: ");
        b = sc.nextInt();
        System.out.print("Enter the bvalue of c: ");
        c = sc.nextInt();

        int average = (a+b+c)/3;

        System.out.println("The average of " + a + ", " + b + ", and " + c + " is: " + average);
        sc.close();
    }
}