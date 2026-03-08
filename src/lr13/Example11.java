package lr13;

public class Example11 {
    public static void main(String[] args) {
        // try-catch-finally
        try {
            int result = 10 / 0;
            System.out.println("Результат: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Поймано ArithmeticException: " + e.getMessage());
        } finally {
            System.out.println("Блок finally выполнен.");
        }
    }
}
