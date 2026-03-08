package lr11;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Example7 {
    // Принимает список строк и минимальную длину, возвращает строки длиннее этого значения.
    public static List<String> filterLongerThan(List<String> strings, int minLength) {
        return strings.stream()
                .filter(Objects::nonNull)
                .filter(s -> s.length() > minLength)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<String> data = Arrays.asList("cat", "elephant", "dog", "giraffe", "ant");
        int minLength = 3;
        List<String> result = filterLongerThan(data, minLength);
        System.out.println(result);
    }
}
