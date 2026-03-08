package lr9;

import java.util.HashMap;
import java.util.Map;

public class Example6 {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();

        map.put(0, "zero");
        map.put(1, "one");
        map.put(2, "three");
        map.put(3, "seven77");
        map.put(4, "cat");
        map.put(5, "banana");
        map.put(6, "orange");
        map.put(7, "window");
        map.put(8, "java");
        map.put(9, "collection");

        System.out.println("Строки, у которых ключ > 5:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            if (entry.getKey() > 5) {
                System.out.println(entry.getValue());
            }
        }

        System.out.println("\nЕсли ключ = 0, вывести строку:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            if (entry.getKey() == 0) {
                System.out.println(entry.getValue());
            }
        }

        long product = 1;
        boolean found = false;

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            if (entry.getValue().length() > 5) {
                product *= entry.getKey();
                found = true;
            }
        }

        System.out.println("\nПроизведение ключей, у которых длина строки > 5:");
        System.out.println(found ? product : "Нет подходящих элементов");
    }
}
