package lr11;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Example4 {
    // Принимает список чисел и возвращает список квадратов этих чисел.
    public static List<Integer> squareNumbers(List<Integer> numbers) {
        return numbers.stream()
                .filter(Objects::nonNull)
                .map(n -> n * n)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<Integer> data = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> result = squareNumbers(data);
        System.out.println(result);
    }
}
