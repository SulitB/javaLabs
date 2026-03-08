package lr11;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Example6 {
    // Принимает список чисел и делитель, возвращает числа, делящиеся на делитель без остатка.
    public static List<Integer> filterDivisible(List<Integer> numbers, int divisor) {
        if (divisor == 0) {
            throw new IllegalArgumentException("Divisor must not be zero");
        }
        return numbers.stream()
                .filter(Objects::nonNull)
                .filter(n -> n % divisor == 0)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<Integer> data = Arrays.asList(3, 4, 6, 7, 8, 9, 12, 14);
        int divisor = 3;
        List<Integer> result = filterDivisible(data, divisor);
        System.out.println(result);
    }
}
