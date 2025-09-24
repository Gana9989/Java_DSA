import java.util.Scanner;

public class perimeter_of_circle {
    public static void main(String[] args) {
        double radius;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius of the circle: ");
        radius = sc.nextDouble();

        double perimeter_of_circle = 2 * 3.14 * radius;

        System.out.println("Perimeter of the circle is: " + perimeter_of_circle);
        sc.close();

    }
}
