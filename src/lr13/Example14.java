package lr13;

public class Example14 {
    public static void main(String[] args) {
        // Использование throws и обработка исключения в main
        try {
            generateException();
        } catch (Exception e) {
            System.out.println("Исключение обработано в main: " + e.getMessage());
        }
    }

    private static void generateException() throws Exception {
        throw new Exception("Проверяемое исключение");
    }
}
