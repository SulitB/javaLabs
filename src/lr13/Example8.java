package lr13;

public class Example8 {
    public static void main(String[] args) {
        // try-finally и генерация исключения в методе
        try {
            try {
                riskyMethod();
            } finally {
                System.out.println("Блок finally выполнен.");
            }
        } catch (RuntimeException e) {
            System.out.println("Исключение обработано в main: " + e.getMessage());
        }
    }

    private static void riskyMethod() {
        throw new RuntimeException("Ошибка из метода");
    }
}
