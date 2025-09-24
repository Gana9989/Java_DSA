import java.util.Scanner;

public class creatingArray {

    public static void main(String[] args) {
        int[][] arr = new int[3][4];

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter elements inside the array: ");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                // arr[i][j] = 1;
                arr[i][j] = sc.nextInt();
            }
        }
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        
        // int m = arr.length; // number of rows
        // int n = arr[0].length;
        sc.close();
    }
}