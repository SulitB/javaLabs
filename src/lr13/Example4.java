package lr13;

public class Example4 {
    public static void main(String[] args) {
        // Перехват исключения через Exception при наличии других catch
        try {
            String text = null;
            System.out.println(text.length());
        } catch (ArithmeticException e) {
            System.out.println("Поймано ArithmeticException");
        } catch (Exception e) {
            System.out.println("Поймано Exception: " + e.getClass().getSimpleName());
        }
    }
}
