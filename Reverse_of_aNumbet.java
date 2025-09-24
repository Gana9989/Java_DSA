import java.util.Scanner;

public class Reverse_of_aNumbet {
    public static void main(String[] args) {
        int num;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to reverse: ");
        num = sc.nextInt();
        int sum = 0;
        int lastDigit;

        while (num > 0) {
            lastDigit = num % 10;
            sum = sum*10 + lastDigit;
            num = num / 10;
        }
        System.out.println("The sum of digits is: " + sum);
        sc.close();
    }
}
