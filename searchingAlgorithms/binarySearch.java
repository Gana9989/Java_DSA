/*
  1. Array should be sorted
 */
import java.util.Scanner;

public class binarySearch {

    public static int BinarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                return mid; 
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1; 
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10, 12};
        int target;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the element to search for: ");
        target = sc.nextInt();
        sc.close();

        int result = BinarySearch(arr, target);

        if (result != -1) {
            System.out.println("Element " + target + " found at index: " + result);
        } else {
            System.out.println("Element " + target + " not found in the array.");
        }
    }
}

// Binary search divides the program in to two parts and checks if the target is in the left or right half, making it efficient for sorted arrays.