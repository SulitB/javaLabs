package lr3;

import java.util.Arrays;

public class Example7 {
    public static void main(String[] args) {
        int size = 10;
        char[] array = new char[size];

        char start = 'а';
        for (int i = 0; i < size; i++) {
            array[i] = (char) (start + i * 2);
        }

        char[] reversed = new char[size];
        for (int i = 0; i < size; i++) {
            reversed[i] = array[size - 1 - i];
        }

        System.out.println("Прямой порядок: " + Arrays.toString(array));
        System.out.println("Обратный порядок: " + Arrays.toString(reversed));
    }
}
