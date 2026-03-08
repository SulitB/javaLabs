package lr3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Example9 {
    public static void main(String[] args) {
        Random random = new Random();

        int size = 10;
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(100);
        }

        System.out.println("Массив: " + Arrays.toString(array));

        int min = array[0];
        List<Integer> indexes = new ArrayList<>();
        indexes.add(0);

        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
                indexes.clear();
                indexes.add(i);
            } else if (array[i] == min) {
                indexes.add(i);
            }
        }

        System.out.println("Минимальное значение: " + min);
        System.out.println("Индексы: " + indexes);
    }
}
