package lr11;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class Example2 {
    // Принимает два массива целых чисел и возвращает массив общих элементов без дубликатов.
    public static int[] intersectArrays(int[] first, int[] second) {
        Set<Integer> secondSet = Arrays.stream(second)
                .boxed()
                .collect(Collectors.toSet());
        return Arrays.stream(first)
                .filter(secondSet::contains)
                .distinct()
                .toArray();
    }

    public static void main(String[] args) {
        int[] first = {1, 2, 2, 3, 4, 5, 6};
        int[] second = {2, 4, 4, 6, 8};
        int[] result = intersectArrays(first, second);
        System.out.println(Arrays.toString(result));
    }
}
