import java.util.*;

public class area_of_parallelogram {
    public static void main(String[] args) {
        double base, height;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of base: ");
        base = sc.nextDouble();
        System.out.print("Enter the value of height: ");
        height = sc.nextDouble();

        double area = base * height;
        System.out.println("Area of parallelogram: " + area);
        sc.close();
    }
}
