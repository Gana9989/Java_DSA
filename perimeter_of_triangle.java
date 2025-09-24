import java.util.Scanner;

public class perimeter_of_triangle {
    public static void main(String[] args) {
        double side1, side2, side3;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of side1: ");
        side1 = sc.nextDouble();
        System.out.print("Enter the value of side2: ");
        side2 = sc.nextDouble();
        System.out.print("Enter the value of side3 ");
        side3 = sc.nextDouble();

        double perimeter_of_triangle = side1 * side2 * side3;

        System.out.println("Perimeter of the triangle is: " + perimeter_of_triangle);
        sc.close();
    }
}