import java.util.Scanner;

public class linearSearch1 {

    public static void main(String[] args) {
        int[] arr = {12,55,4,6,78,99,63,24,78};

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the element to search: ");
        int target = sc.nextInt();
        sc.close();

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.println("Element found at index: " + i);
                break;
            } else if (i == arr.length - 1) {
                System.out.println("Element not found in the array.");
            }
        }       
    }
}