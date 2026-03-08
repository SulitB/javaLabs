package lr11;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Example10 {
    // Принимает список чисел и порог, возвращает числа меньше указанного значения.
    public static List<Integer> filterLessThan(List<Integer> numbers, int maxValue) {
        return numbers.stream()
                .filter(Objects::nonNull)
                .filter(n -> n < maxValue)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<Integer> data = Arrays.asList(2, 4, 6, 8, 10, 12, 1);
        int maxValue = 7;
        List<Integer> result = filterLessThan(data, maxValue);
        System.out.println(result);
    }
}
