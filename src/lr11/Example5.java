package lr11;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Example5 {
    // Принимает список строк и подстроку, возвращает строки, содержащие эту подстроку.
    public static List<String> filterBySubstring(List<String> strings, String substring) {
        return strings.stream()
                .filter(Objects::nonNull)
                .filter(s -> s.contains(substring))
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<String> data = Arrays.asList("functional", "style", "stream", "team", "testing");
        String substring = "st";
        List<String> result = filterBySubstring(data, substring);
        System.out.println(result);
    }
}
