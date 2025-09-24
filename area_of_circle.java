import java.util.*;
public class area_of_circle {
    public static void main(String[] args) {
        double r;
        Scanner sc = new Scanner(System.in);
        r = sc.nextDouble();
        double area_of_circle = 3.14 * r * r;
        System.out.println("Area of Circle: " + area_of_circle);
        sc.close();
    }
}
