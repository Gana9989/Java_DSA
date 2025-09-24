import java.util.Scanner;

public class area_of_equilateral_triangle {
    public static void main(String[] args) {
        double s1, s2;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first side of equilateral triangle: ");
        s1 = sc.nextDouble();
        System.out.print("Enter the second side of equilateral triangle: ");
        s2 = sc.nextDouble();

        double area_of_equilateral_triangle = (Math.sqrt(3)/4) * s1 * s2;

        System.out.println("Area of the equilateral triangle is: " + area_of_equilateral_triangle);
        sc.close();
    }
}
