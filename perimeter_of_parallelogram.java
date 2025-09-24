import java.util.*;

public class perimeter_of_parallelogram {
    public static void main(String[] args) {
        double base, side;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of base: ");
        base = sc.nextDouble();
        System.out.print("Enter value of side: ");
        side = sc.nextDouble();

        double perimeter_of_parallelogram = 2 * (base + side);

        System.out.println("Perimeter of the parallelogram is: " + perimeter_of_parallelogram);
        sc.close();
    }
}
