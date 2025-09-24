import java.util.Scanner;

public class _07_input {
    public static void main(String[] args) {
        double r;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter r value: ");
        r = sc.nextDouble();
        double area_of_circle = 3.14 * r * r;

        System.out.println("The area of the circle with radious " + r + " is: " + area_of_circle);
        sc.close();
    }
}
