import java.util.Scanner;

public class prob3_on_input {

    public static void main(String[] args) {
        float pencil_price, pen_price, eraser_price;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the price of a pencil: ");
        pencil_price = sc.nextFloat();
        System.out.print("Enter the price of a pen: ");
        pen_price = sc.nextFloat();
        System.out.print("Enter the price of a eraser: ");
        eraser_price = sc.nextFloat();
        
        float total_price = pencil_price + pen_price + eraser_price;

        System.out.println("The total bill is: " + total_price);
        sc.close();
    }
}