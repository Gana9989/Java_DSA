public class largestInTheArray {

    public static void main(String[] args) {
        int arr[] = {1,5,4,8,9,7,69,78,65,32,47,1,2,1,6};
        int maximum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int current = arr[i];
            // if (current > maximum) {
            //     maximum = current;
            // }
            // Instead of using an if statement, we can use Math.max
            maximum = Math.max(maximum, current);
        }
        System.out.println("The largest number in the array is: " + maximum);
    }
}

