import java.util.Scanner;

public class linearSearch {

    // Linear search method
    public static int linearsearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i; // Return index if found
            }
        }
        return -1; // Return -1 if not found
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10, 12};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the element to search: ");
        int target = sc.nextInt();
        sc.close();

        int result = linearsearch(arr, target);

        if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found in the array.");
        }
    }
}