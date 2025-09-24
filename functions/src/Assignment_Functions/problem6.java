//Print numbers from 5 to 1
package Assignment_Functions;

import java.util.Scanner;

public class problem6 {
    public static void printNumbers(int n) {
        if (n == 0) {
            return;
        }

        System.out.println(n);
        printNumbers(n - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value: ");
        int n = sc.nextInt();

        printNumbers(n); //5
    }

}
