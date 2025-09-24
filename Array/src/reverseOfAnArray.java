public class reverseOfAnArray {
    public static void reverseAnArray(int arr[], int n) {
        for (int i = 0; i < n / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[n - i - 1];
            arr[n - i - 1] = temp;
        }

        System.out.println("\nReversed array:");
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        int n = arr.length;

        System.out.println("Original array:");
        for (int i : arr) {
            System.out.print(i + " ");
        }

        // Reversing the array
        // for (int i = 0; i < n / 2; i++) {
        //     int temp = arr[i];
        //     arr[i] = arr[n - i - 1];
        //     arr[n - i - 1] = temp;
        // }

        // System.out.println("\nReversed array:");
        // for (int i : arr) {
        //     System.out.print(i + " ");
        // }
        reverseAnArray(arr, n);
    }
}
