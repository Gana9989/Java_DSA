import java.util.Scanner;

public class searchInSortedMatrix {
    public static void searchInSorted(int matrix[][], int target) {
        // It is not the better approach but it works fine
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == target) {
                    System.out.println("Element found at position: (" + i + ", " + j + ")");
                    return;
                }
            }
        }
        System.out.println("Element not found in the matrix.");
    }

    public static void searchInSortedBetter(int matrix[][], int target) {
        int row = 0;
        int col = matrix[0].length - 1;

        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] == target) {
                System.out.println("Element found at position: (" + row + ", " + col + ")");
                return;
            } else if (matrix[row][col] > target) {
                col--;
            } else {
                row++;
            }
        }
        System.out.println("Element not found in the matrix.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int columns = sc.nextInt();

        int matrix[][] = new int[rows][columns];
        System.out.println("\nEnter elements of the array: ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nThe given matrix is: ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.print("\nEnter the element to search: ");
        int target = sc.nextInt();

        searchInSortedBetter(matrix, target);
        sc.close();
    }
}


/* 
Sample Input:
3
3
1 2 3
4 5 6
7 8 9
5

Sample Output:
Element found at position: (1, 1)
*/