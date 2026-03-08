package lr4;

import java.util.Random;

public class Example6 {
    public static void main(String[] args) {
        int rows = 5;
        int cols = 6;
        int[][] array = new int[rows][cols];
        var random = new Random();

        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                array[y][x] = random.nextInt(0, 100);
            }
        }

        int rowToRemove = random.nextInt(rows);
        int colToRemove = random.nextInt(cols);
        int[][] reduced = new int[rows - 1][cols - 1];

        int newY = 0;
        for (int y = 0; y < rows; y++) {
            if (y == rowToRemove) {
                continue;
            }
            int newX = 0;
            for (int x = 0; x < cols; x++) {
                if (x == colToRemove) {
                    continue;
                }
                reduced[newY][newX] = array[y][x];
                newX++;
            }
            newY++;
        }

        System.out.println("Original array:");
        printMatrix(array);
        System.out.printf("Removed row: %d, removed column: %d%n", rowToRemove, colToRemove);
        System.out.println("Result array:");
        printMatrix(reduced);
    }

    private static void printMatrix(int[][] array) {
        for (int[] row : array) {
            for (int value : row) {
                System.out.printf("%4d", value);
            }
            System.out.println();
        }
        System.out.println();
    }
}
