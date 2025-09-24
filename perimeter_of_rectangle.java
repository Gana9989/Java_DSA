import java.util.*;
public class perimeter_of_rectangle {
    public static void main(String[] args) {
        double length, width;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of length: ");
        length = sc.nextDouble();
        System.out.print("Enter the value of width: ");
        width = sc.nextDouble();

        double perimeter_of_rectangle = 2 * (length + width);

        System.out.println("Perimeter of the rectangle is: " + perimeter_of_rectangle);
        sc.close();
    }
}
