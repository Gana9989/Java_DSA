import java.util.Scanner;

public class area_of_isosceles {

    public static void main(String[] args) {
        double base,length;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of base: ");
        base = sc.nextDouble();
        System.out.print("Enter the value of length: ");
        length = sc.nextDouble();
        double area = (base * length) / 2;
        System.out.println("Area of Isosceles Triangle: " + area);
        sc.close();
    }
}