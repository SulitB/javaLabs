package lr13;

public class Example7 {
    public static void main(String[] args) {
        // Повторно выброшенное исключение обрабатывается внешним catch
        try {
            runWithRethrow();
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Внешний catch: " + e.getMessage());
        }
        System.out.println("Программа завершилась корректно.");
    }

    private static void runWithRethrow() {
        try {
            int[] values = new int[2];
            System.out.println(values[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Внутренний catch: " + e.getMessage());
            throw e;
        }
    }
}
