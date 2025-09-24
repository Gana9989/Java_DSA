public class subArrays {

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int subArray = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                subArray++;

                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");
                }
                System.out.println();
            }
        }
        System.out.println("Total Subarrays: " + subArray);
    }
}