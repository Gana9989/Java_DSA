public class selectionSort {
    public static void swap(int i, int j, int[] arr) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void SelectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // int temp = arr[minIndex];
            // arr[minIndex] = arr[i];
            // arr[i] = temp;
            
            swap(i, minIndex, arr); // calling swap function instead of writing swap logic here
        }
    }
    public static void main(String[] args) {
        int[] arr = {7,8,4,6,9,3,2,1};

        SelectionSort(arr);

        for (Integer i : arr) {
            System.out.print(i + " ");
        }
    }
}