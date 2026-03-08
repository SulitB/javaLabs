package lr13;

public class Example12 {
    public static void main(String[] args) {
        // Использование IllegalArgumentException
        try {
            checkAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано IllegalArgumentException: " + e.getMessage());
        }
    }

    private static void checkAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Возраст не может быть отрицательным.");
        }
        System.out.println("Возраст принят: " + age);
    }
}
