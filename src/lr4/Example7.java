package lr4;

public class Example7 {
    public static void main(String[] args) {
        int rows = 5;
        int cols = 6;
        int[][] array = new int[rows][cols];

        int value = 1;
        int col = cols - 1;

        for (int row = 0; row < rows && col >= 0; row++) {
            if (row % 2 == 0) {
                for (int x = 0; x <= col; x++) {
                    array[row][x] = value++;
                }
            } else {
                for (int x = col; x >= 0; x--) {
                    array[row][x] = value++;
                }
            }

            // Fill the current rightmost column top-to-bottom, then move it left.
            if (row + 1 < rows) {
                for (int y = row + 1; y < rows; y++) {
                    array[y][col] = value++;
                }
            }

            col--;
        }

        for (int[] row : array) {
            for (int number : row) {
                System.out.printf("%4d", number);
            }
            System.out.println();
        }
    }
}
