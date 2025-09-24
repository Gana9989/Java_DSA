public class reverseOfArray {

    public static void main(String[] args) {
        int arr[] = {5,4,8,9,2,1,7,8};

        System.out.print("The reverse of an Array is: ");
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
    }
}