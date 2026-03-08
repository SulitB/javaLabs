package lr13;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Example18 {
    public static void main(String[] args) {
        // Демонстрация ошибок при выводе столбца матрицы
        demoWrongColumnInput();
        demoOutOfRangeColumn();
    }

    private static void demoWrongColumnInput() {
        Scanner scanner = new Scanner("2 2 1 2 3 4 abc");
        try {
            System.out.println("Демо 1: ввод строки вместо номера столбца.");
            readAndPrintColumn(scanner);
        } catch (InputMismatchException e) {
            System.out.println("Поймано InputMismatchException: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано IllegalArgumentException: " + e.getMessage());
        } finally {
            System.out.println("Завершение демо 1.\n");
            scanner.close();
        }
    }

    private static void demoOutOfRangeColumn() {
        Scanner scanner = new Scanner("2 2 1 2 3 4 5");
        try {
            System.out.println("Демо 2: номер столбца вне диапазона.");
            readAndPrintColumn(scanner);
        } catch (InputMismatchException e) {
            System.out.println("Поймано InputMismatchException: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано IllegalArgumentException: " + e.getMessage());
        } finally {
            System.out.println("Завершение демо 2.");
            scanner.close();
        }
    }

    private static void readAndPrintColumn(Scanner scanner) {
        int rows = scanner.nextInt();
        int cols = scanner.nextInt();
        int[][] matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }

        int columnNumber = scanner.nextInt();
        if (columnNumber < 1 || columnNumber > cols) {
            throw new IllegalArgumentException("Нет столбца с таким номером.");
        }

        int columnIndex = columnNumber - 1;
        for (int i = 0; i < rows; i++) {
            System.out.println(matrix[i][columnIndex]);
        }
    }
}
