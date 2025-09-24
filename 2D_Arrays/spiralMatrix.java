import java.util.Scanner;

public class spiralMatrix {
    public static void printspiral (int matrix[][]) {
        int startRow = 0;
        int startCol = 0;
        int endRow = matrix.length - 1;
        int endCol = matrix[0].length - 1;

        System.out.println("\nThe spiral matrix is: ");
        while (startRow <= endRow && startCol <= endCol) {
            // top
            for (int j = startCol; j <= endCol; j++) {
                System.out.print(matrix[startRow][j] + " ");
            }

            // right
            for (int i = startRow + 1; i <= endRow; i++) {
                System.out.print(matrix[i][endCol] + " ");
            }

            // bottom
            for (int j = endCol - 1; j >= startCol; j--) {
                if (startRow == endRow) {
                    break;
                }
                System.out.print(matrix[endRow][j] + " ");
            }

            // left
            for (int i = endRow - 1; i >= startRow + 1; i--) {
                if (startCol == endCol) {
                    break;
                }
                System.out.print(matrix[i][startCol] + " ");
            }

            startRow++;
            startCol++;
            endRow--;
            endCol--;
        }
    }
    public static void main(String[] args) {
        // int matrix[][] = {
        //     {1, 2, 3, 4},
        //     {5, 6, 7, 8},
        //     {9, 10, 11, 12},
        //     {13, 14, 15, 16}
        // };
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

        
        printspiral(matrix);
        sc.close();
    }
}