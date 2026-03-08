package lr4;

public class Example4 {
    public static void main(String[] args) {
        int height = 11;
        int width = 23;
        char[][] array = new char[height][width];

        for (int y = 0; y < height; y++) {
            int maxX = (int) ((long) y * (width - 1) / (height - 1));
            for (int x = 0; x < width; x++) {
                array[y][x] = x <= maxX ? '2' : ' ';
            }
        }

        for (char[] row : array) {
            for (char column : row) {
                System.out.print(column);
            }
            System.out.println();
        }
    }
}
