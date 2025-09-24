// Sum of all numbers until zero is entered
import java.util.Scanner;

public class SumOfAllNumbers_till_zero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number;
        int sum = 0;

        System.out.println("Enter numbers (enter 0 to stop):");

        while (true) {
            number = sc.nextInt();

            if (number == 0) {
                break; // exit loop when user enters 0
            }

            sum += number; // add to sum
        }

        System.out.println("Sum of all numbers: " + sum);
        sc.close();
    }
}

