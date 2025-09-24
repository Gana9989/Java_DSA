import java.util.Scanner;

public class area_of_rhombus {
    public static void main(String[] args) {
        double base, height;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the base: ");
        base = sc.nextDouble();
        System.out.print("Enter the height: ");
        height = sc.nextDouble();

        double area = (base * height) / 2;

        System.out.println("Area of the rhombus is: " + area);
        sc.close();
    }
}
