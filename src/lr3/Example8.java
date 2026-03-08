package lr3;

import java.util.Arrays;

public class Example8 {
    private static boolean isVowel(char c) {
        return c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U';
    }

    public static void main(String[] args) {
        int size = 10;
        char[] consonants = new char[size];

        int index = 0;
        for (char c = 'A'; c <= 'Z' && index < size; c++) {
            if (!isVowel(c)) {
                consonants[index++] = c;
            }
        }

        System.out.println("Согласные буквы: " + Arrays.toString(consonants));
    }
}
