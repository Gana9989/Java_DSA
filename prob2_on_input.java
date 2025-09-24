import java.util.Scanner;

public class prob2_on_input {
    public static void main(String[] args) {
        int side_of_square;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the side length of the square: ");
        side_of_square = sc.nextInt();

        int area_of_square = side_of_square*side_of_square;

        System.out.println("Area of square is: " + area_of_square);
        sc.close();
    }
}
