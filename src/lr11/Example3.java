package lr11;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Example3 {
    // Принимает список строк и возвращает список строк, начинающихся с большой буквы.
    public static List<String> filterCapitalized(List<String> strings) {
        return strings.stream()
                .filter(Objects::nonNull)
                .filter(s -> !s.isEmpty() && Character.isUpperCase(s.charAt(0)))
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<String> data = Arrays.asList("Hello", "world", "Java", "stream", "API", "code");
        List<String> result = filterCapitalized(data);
        System.out.println(result);
    }
}
