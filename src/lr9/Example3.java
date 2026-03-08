package lr9;

import java.util.Scanner;

public class Example3 {
        public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите размер массива: ");
        int size = scanner.nextInt();

        int[] array = new int[size];

        System.out.println("Введите элементы массива:");
        inputArray(array, 0, scanner);

        System.out.println("Массив:");
        outputArray(array, 0);
    }

    static void inputArray(int[] array, int index, Scanner scanner) {
        if (index == array.length) {
            return;
        }
        System.out.print("array[" + index + "] = ");
        array[index] = scanner.nextInt();
        inputArray(array, index + 1, scanner);
    }

    static void outputArray(int[] array, int index) {
        if (index == array.length) {
            return;
        }
        System.out.print(array[index] + " ");
        outputArray(array, index + 1);
    }
}
