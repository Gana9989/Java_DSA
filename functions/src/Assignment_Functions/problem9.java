//Print factorial
package Assignment_Functions;

import java.util.Scanner;

public class problem9 {
    public static int calfactorial (int n) {
        if (n == 1 || n == 0) {
            return 1;
        }
        int fact_nm1 = calfactorial(n - 1);
        int fact_n = n * fact_nm1;
        return fact_n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Eneter n value: ");
        int n = sc.nextInt();
        int ans = calfactorial(n);
        System.out.println(ans);
    }
}
