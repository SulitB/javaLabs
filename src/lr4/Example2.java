package lr4;

public class Example2 {
    public static void main(String[] args) {
        int height = 11;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x <= y; x++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
