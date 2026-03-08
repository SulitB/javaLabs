package lr4;

import java.util.Random;

public class Example5 {
    public static void main(String[] args) {
        int rows = 3;
        int cols = 5;
        int[][] array = new int[rows][cols];
        int[][] transposed = new int[cols][rows];
        var random = new Random();

        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                array[y][x] = random.nextInt(0, 100);
            }
        }

        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                transposed[x][y] = array[y][x];
            }
        }

        System.out.println("Original array:");
        printMatrix(array);
        System.out.println("Transposed array:");
        printMatrix(transposed);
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
