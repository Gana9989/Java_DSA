import java.util.*;

public class _06_InvertedHalf_pyramid {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n value: ");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            int stars = n-i+1;
            for (int j = 1; j <= stars; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}
