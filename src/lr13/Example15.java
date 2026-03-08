package lr13;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Example15 {
    public static void main(String[] args) {
        // Среднее значение среди положительных элементов массива
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Введите размер массива: ");
            int size = scanner.nextInt();
            if (size <= 0) {
                throw new IllegalArgumentException("Размер массива должен быть больше 0.");
            }

            int[] values = new int[size];
            int sum = 0;
            int count = 0;

            for (int i = 0; i < size; i++) {
                System.out.print("Элемент " + i + ": ");
                values[i] = scanner.nextInt();
                if (values[i] > 0) {
                    sum += values[i];
                    count++;
                }
            }

            if (count == 0) {
                System.out.println("Положительных элементов нет. Среднее значение не вычисляется.");
            } else {
                double average = (double) sum / count;
                System.out.println("Среднее положительных элементов: " + average);
            }
        } catch (InputMismatchException e) {
            System.out.println("Ошибка ввода: ожидалось целое число.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } finally {
            System.out.println("Завершение программы.");
            scanner.close();
        }
    }
}
