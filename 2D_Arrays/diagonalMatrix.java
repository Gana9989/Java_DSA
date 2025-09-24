import java.util.Scanner;

public class diagonalMatrix {
    public static void diagonalSum(int matrix[][]) { //O(n^2)
        // diagonal sum
        int sum = 0;

        // Big TimeComplexity
        // for (int i = 0; i < matrix.length; i++) {
        //     for (int j = 0; j < matrix[0].length; j++) {
        //         if (i == j) {
        //             sum += matrix[i][j];
        //         } else if (i + j == matrix.length - 1) {
        //             sum += matrix[i][j];
        //         }
        //     }
        // }

        // Small TimeComplexity
        for (int i = 0; i < matrix.length; i++) {
            // pd-primarydiagonal
            sum += matrix[i][i];

            // Sd-SecondaryDiagonal
            if (i != matrix.length - 1 - i){
                sum += matrix[i][matrix.length - i - 1];
            }
        }
        System.out.println("Diagonal sum = " + sum);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of coloums: ");
        int coloums = sc.nextInt();
        
        int matrix[][] = new int[rows][coloums];
        System.out.println("\nEnter elements of the array: ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < coloums; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nThe given matrix is: ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < coloums; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        
        diagonalSum(matrix);
        sc.close();
    }
}
