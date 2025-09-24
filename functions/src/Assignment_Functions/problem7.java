//Print numbers from 1 to 5
package Assignment_Functions;

import java.util.Scanner;

public class problem7 {
    public static void printNumbers(int n) {
        if (n == 6) {
            return;
        }

        System.out.println(n);
        printNumbers(n + 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n value: ");
        int n = sc.nextInt();

        printNumbers(n);
    }
}
