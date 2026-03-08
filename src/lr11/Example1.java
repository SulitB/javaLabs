package lr11;

import java.util.Arrays;

public class Example1 {
    // Принимает массив целых чисел и возвращает массив только с четными числами.
    public static int[] filterEven(int[] numbers) {
        return Arrays.stream(numbers)
                .filter(n -> n % 2 == 0)
                .toArray();
    }

    public static void main(String[] args) {
        int[] data = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] result = filterEven(data);
        System.out.println(Arrays.toString(result));
    }
}
