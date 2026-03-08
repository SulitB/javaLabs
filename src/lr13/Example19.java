package lr13;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Example19 {
    public static void main(String[] args) {
        // Сумма элементов массива byte с контролем ошибок
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Введите размер массива: ");
            int size = scanner.nextInt();
            if (size <= 0) {
                throw new IllegalArgumentException("Размер массива должен быть больше 0.");
            }

            int sum = 0;
            for (int i = 0; i < size; i++) {
                System.out.print("Элемент " + i + ": ");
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

            System.out.println("Сумма элементов (в пределах byte): " + sum);
        } catch (InputMismatchException e) {
            System.out.println("Ошибка ввода: ожидалось целое число.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Ошибка переполнения: " + e.getMessage());
        } finally {
            System.out.println("Завершение программы.");
            scanner.close();
        }
    }
}
