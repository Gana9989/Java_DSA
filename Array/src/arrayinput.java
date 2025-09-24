import java.util.*;

public class arrayinput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of an array: ");

        int n = sc.nextInt();
        int arr[] = new int[n];
//      input
        System.out.println("Enter " + n + " elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

//        output
        System.out.println("Array elements are:");
//        for (int i = 0; i < n; i++) {
//            System.out.println(arr[i]);
//        }
//        For-each or simplified loop
        for (int i:arr) {
            System.out.print(i + " ");
        }

        sc.close();
    }
}
