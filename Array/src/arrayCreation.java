import java.util.Scanner;

public class arrayCreation {
    public static void main(String[] args) {
        /*int[] arr = {10,25,33,69,78,54,25,69,77,29};
        int[] arr = new int[10];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = Scanner.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        for (Integer i:arr) {
            System.out.println(i);
        }*/

        Scanner sc = new Scanner(System.in);

        // Step 1: Declare array size
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        // Step 2: Declare array
        int[] arr = new int[n];

        // Step 3: Take input using for loop
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Step 4: Print array using for loop
        System.out.println("The array elements are:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        sc.close();

    }
}
