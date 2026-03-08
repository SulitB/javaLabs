package lr13;

public class Example13 {
    public static void main(String[] args) {
        // Обработка ошибок при работе с аргументами main
        try {
            if (args.length < 2) {
                throw new IllegalArgumentException("Нужно передать два целых числа.");
            }
            int a = Integer.parseInt(args[0]);
            int b = Integer.parseInt(args[1]);
            System.out.println("Частное: " + (a / b));
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: аргументы должны быть числами.");
        } catch (ArithmeticException e) {
            System.out.println("Ошибка деления: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
