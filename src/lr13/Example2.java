package lr13;

public class Example2 {
    public static void main(String[] args) {
        // Исключение перехватывается обработчиком предка (Exception)
        try {
            throw new RuntimeException("Исключение как RuntimeException");
        } catch (Exception e) {
            System.out.println("Поймано Exception: " + e.getMessage());
        }
        System.out.println("Программа продолжила работу.");
    }
}
