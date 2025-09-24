import java.util.Scanner;

public class Conditional_statements5 {
    public static void main(String[] args) {
        int income;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your income: ");
        income = sc.nextInt();
        if (income <= 50000) {
            System.out.println("No Tax");
        } else if (income <= 100000) {
            System.out.println("Tax " + (income * 0.1));
        } else {
            System.out.println("Tax " + (income * 0.2));
        }
        sc.close();
    }
}
