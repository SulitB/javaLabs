package lr13;

public class Example5 {
    public static void main(String[] args) {
        // Исправленная версия: добавлен подходящий обработчик
        try {
            Integer.parseInt("не число");
            System.out.println("Эта строка не будет выведена.");
        } catch (ArithmeticException e) {
            System.out.println("Поймано ArithmeticException");
        } catch (NumberFormatException e) {
            System.out.println("Поймано NumberFormatException: " + e.getMessage());
        }
        System.out.println("Программа завершена без аварии.");
    }
}
