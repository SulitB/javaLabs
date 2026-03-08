package lr13;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Example16 {
    public static void main(String[] args) {
        // Демонстрация ошибок для задачи со средним значением
        demoWrongInput();
        demoTypeMismatch();
        demoNoPositiveElements();
    }

    private static void demoWrongInput() {
        Scanner scanner = new Scanner("abc");
        try {
            System.out.println("Демо 1: ввод строки вместо числа.");
            int size = scanner.nextInt();
            System.out.println("Размер: " + size);
        } catch (InputMismatchException e) {
            System.out.println("Поймано InputMismatchException: " + e.getMessage());
        } finally {
            System.out.println("Завершение демо 1.\n");
            scanner.close();
        }
    }

    private static void demoTypeMismatch() {
        Scanner scanner = new Scanner("9999999999999999999");
        try {
            System.out.println("Демо 2: число вне диапазона int.");
            int size = scanner.nextInt();
            System.out.println("Размер: " + size);
        } catch (InputMismatchException e) {
            System.out.println("Поймано InputMismatchException: " + e.getMessage());
        } finally {
            System.out.println("Завершение демо 2.\n");
            scanner.close();
        }
    }

    private static void demoNoPositiveElements() {
        try {
            System.out.println("Демо 3: положительных элементов нет.");
            int[] values = {-5, -2, 0};
            int sum = 0;
            int count = 0;
            for (int value : values) {
                if (value > 0) {
                    sum += value;
                    count++;
                }
            }
            if (count == 0) {
                throw new IllegalStateException("Положительных элементов нет.");
            }
            System.out.println("Среднее: " + (double) sum / count);
        } catch (IllegalStateException e) {
            System.out.println("Поймано IllegalStateException: " + e.getMessage());
        } finally {
            System.out.println("Завершение демо 3.");
        }
    }
}
