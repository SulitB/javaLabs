package lr6;

import java.util.Arrays;

public class Example7 {
    public static void main(String[] args) {
        System.out.println("array " + Arrays.toString(mapToInt(new char[]{'0', '1', '2', '3', '4'})));
    }

    private static int[] mapToInt(char[] array) {
        var result = new int[array.length];
        for (var i = 0; i < array.length; i++) {
            result[i] = array[i];
        }
        return result;
    }
}
