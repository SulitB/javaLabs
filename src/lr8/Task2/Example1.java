package lr8.Task2;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Example1 {
    private static void writeUtf8String(DataOutputStream out, String value) throws IOException {
        final var bytes = value.getBytes(StandardCharsets.UTF_8);
        out.writeInt(bytes.length);
        out.write(bytes);
    }

    private static String readUtf8String(DataInputStream in) throws IOException {
        final var length = in.readInt();
        final var bytes = new byte[length];
        in.readFully(bytes);
        return new String(bytes, StandardCharsets.UTF_8);
    }

    public static void main(String[] args) throws IOException {
        final var file1 = new File("./src/lr8/Task2/input.bin");
        final var file2 = new File("./src/lr8/Task2/output.bin");

        if (file1.createNewFile()) {
            System.out.println("created new input file");
        }

        if (file2.createNewFile()) {
            System.out.println("created new output file");
        }

        try (final var out = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file1)))) {
            writeUtf8String(out, "First line\n");
            writeUtf8String(out, "Second line\n");
            out.writeDouble(42.123);
            out.writeDouble(-1.0 / 3);
            out.writeDouble(Math.PI);
            out.writeDouble(-Math.E);
            out.writeDouble(Math.pow(Math.PI, Math.E));
        }

        System.out.println("Start copying...");

        try (
            final var in = new DataInputStream(new BufferedInputStream(new FileInputStream(file1)));
            final var out = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file2)))
        ) {
            readUtf8String(in);
            final var secondLine = readUtf8String(in);
            writeUtf8String(out, secondLine);

            for (var i = 0; i < 5; i++) {
                final var number = in.readDouble();
                if (number > 0) {
                    out.writeDouble(number);
                }
            }
        }

        System.out.println("done");
        System.out.println("Start testing...");

        try (final var in = new DataInputStream(new BufferedInputStream(new FileInputStream(file2)))) {
            System.out.print(readUtf8String(in));
            while (true) {
                try {
                    System.out.println(in.readDouble());
                } catch (EOFException e) {
                    break;
                }
            }
        }

        System.out.println("done");
    }
}
