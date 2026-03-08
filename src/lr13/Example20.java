package lr13;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Example20 {
    public static void main(String[] args) {
        // Демонстрация ошибок при суммировании элементов byte
        demoWrongInput();
        demoOutOfRangeValue();
        demoOverflow();
    }

    private static void demoWrongInput() {
        Scanner scanner = new Scanner("x");
        try {
            System.out.println("Демо 1: ввод строки вместо числа.");
            int sum = sumBytesFromScanner(scanner);
            System.out.println("Сумма: " + sum);
        } catch (InputMismatchException e) {
            System.out.println("Поймано InputMismatchException: " + e.getMessage());
        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println("Поймано исключение: " + e.getMessage());
        } finally {
            System.out.println("Завершение демо 1.\n");
            scanner.close();
        }
    }

    private static void demoOutOfRangeValue() {
        Scanner scanner = new Scanner("1 200");
        try {
            System.out.println("Демо 2: значение вне диапазона byte.");
            int sum = sumBytesFromScanner(scanner);
            System.out.println("Сумма: " + sum);
        } catch (InputMismatchException e) {
            System.out.println("Поймано InputMismatchException: " + e.getMessage());
        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println("Поймано исключение: " + e.getMessage());
        } finally {
            System.out.println("Завершение демо 2.\n");
            scanner.close();
        }
    }

    private static void demoOverflow() {
        Scanner scanner = new Scanner("2 100 100");
        try {
            System.out.println("Демо 3: переполнение суммы.");
            int sum = sumBytesFromScanner(scanner);
            System.out.println("Сумма: " + sum);
        } catch (InputMismatchException e) {
            System.out.println("Поймано InputMismatchException: " + e.getMessage());
        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println("Поймано исключение: " + e.getMessage());
        } finally {
            System.out.println("Завершение демо 3.");
            scanner.close();
        }
    }

    private static int sumBytesFromScanner(Scanner scanner) {
        int size = scanner.nextInt();
        if (size <= 0) {
            throw new IllegalArgumentException("Размер массива должен быть больше 0.");
        }

        int sum = 0;
        for (int i = 0; i < size; i++) {
            int value = scanner.nextInt();
            if (value < Byte.MIN_VALUE || value > Byte.MAX_VALUE) {
                throw new IllegalArgumentException("Число вне диапазона типа byte.");
            }

            int newSum = sum + value;
            if (newSum < Byte.MIN_VALUE || newSum > Byte.MAX_VALUE) {
                throw new ArithmeticException("Сумма выходит за пределы типа byte.");
            }
            sum = newSum;
        }
        return sum;
    }
}
