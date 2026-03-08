package lr13;

public class Example1 {
    public static void main(String[] args) {
        // Генерация и перехват RuntimeException
        try {
            throw new RuntimeException("Ошибка времени выполнения");
        } catch (RuntimeException e) {
            System.out.println("Поймано RuntimeException: " + e.getMessage());
        }
        System.out.println("Программа продолжила работу.");
    }
}
