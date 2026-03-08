package lr11;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Example8 {
    // Принимает список чисел и порог, возвращает числа больше указанного значения.
    public static List<Integer> filterGreaterThan(List<Integer> numbers, int minValue) {
        return numbers.stream()
                .filter(Objects::nonNull)
                .filter(n -> n > minValue)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<Integer> data = Arrays.asList(1, 5, 7, 10, 12, 3, 8);
        int minValue = 6;
        List<Integer> result = filterGreaterThan(data, minValue);
        System.out.println(result);
    }
}
