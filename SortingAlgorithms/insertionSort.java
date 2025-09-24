public class insertionSort {
    public static void InsertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int curr = arr[i];
            int prev = i - 1;
            // Move elements greater than key to one position ahead
            while (prev >= 0 && arr[prev] > curr) {
                arr[prev + 1] = arr[prev];
                prev--;
            }
            arr[prev + 1] = curr;
        }
    }

    public static void main(String[] args) {
        int[] arr = {7, 8, 4, 6, 9, 3, 2, 1};
        InsertionSort(arr);

        // Print sorted array
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}