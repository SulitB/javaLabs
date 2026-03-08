package lr8.Task3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class Example1 {
    private static final String VOWELS =
        "\u0430\u0435\u0451\u0438\u043e\u0443\u044b\u044d\u044e\u044f";

    private static boolean startsWithConsonant(String word) {
        if (word.isEmpty()) {
            return false;
        }

        final var first = word.substring(0, 1).toLowerCase(Locale.forLanguageTag("ru"));
        final var ch = first.charAt(0);
        if (!Character.isLetter(ch)) {
            return false;
        }

        if (ch == '\u044a' || ch == '\u044c') {
            return false;
        }

        return VOWELS.indexOf(ch) < 0;
    }

    public static void main(String[] args) throws IOException {
        final var file1 = new File("./src/lr8/Task3/text1.txt");
        final var file2 = new File("./src/lr8/Task3/text2.txt");

        if (file2.createNewFile()) {
            System.out.println("created new output file");
        }

        try (
            final var reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file1), StandardCharsets.UTF_8)
            );
            final var writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file2), StandardCharsets.UTF_8)
            )
        ) {
            String line;
            var lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                final var words = line.split("[^\\p{L}]+");
                final var selected = new StringBuilder();
                var count = 0;

                for (var word : words) {
                    if (!startsWithConsonant(word)) {
                        continue;
                    }

                    if (count > 0) {
                        selected.append(' ');
                    }
                    selected.append(word);
                    count++;
                }

                writer.write("Line " + lineNumber + " (" + count + "):");
                if (count > 0) {
                    writer.write(' ');
                    writer.write(selected.toString());
                }
                writer.newLine();
                lineNumber++;
            }
        }
    }
}
