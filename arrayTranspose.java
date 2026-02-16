import java.util.Scanner;

public class arrayTranspose {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read dimensions
        System.out.print("Enter the number of rows (n): ");
        int n = scanner.nextInt();
        System.out.print("Enter the number of columns (m): ");
        int m = scanner.nextInt();

        // Initialize and read the matrix
        int[][] matrix = new int[n][m];
        System.out.println("Enter the matrix elements row by row:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.printf("Element at [%d][%d]: ", i, j);
                matrix[i][j] = scanner.nextInt();
            }
        }

        // Print the transpose
        System.out.println("\nThe transpose is:");
        for (int j = 0; j < m; j++) {
            for (int i = 0; i < n; i++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();  // Newline after each row
        }

        scanner.close();
    }
}
