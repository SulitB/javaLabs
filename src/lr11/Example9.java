package lr11;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Example9 {
    // Принимает список строк и возвращает строки, содержащие только буквы.
    public static List<String> filterOnlyLetters(List<String> strings) {
        return strings.stream()
                .filter(Objects::nonNull)
                .filter(s -> s.matches("\\p{L}+"))
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<String> data = Arrays.asList("Hello", "World123", "Java", "API!", "Stream");
        List<String> result = filterOnlyLetters(data);
        System.out.println(result);
    }
}
