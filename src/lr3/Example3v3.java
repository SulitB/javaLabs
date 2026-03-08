package lr3;

import java.math.BigInteger;
import java.util.Scanner;

public class Example3v3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите количество чисел Фибоначчи: ");
        int count = in.nextInt();

        if (count <= 0) {
            System.out.println("Количество должно быть больше нуля.");
            in.close();
            return;
        }

        BigInteger first = BigInteger.ONE;
        BigInteger second = BigInteger.ONE;
        StringBuilder result = new StringBuilder();

        int i = 1;
        do {
            if (i == 1) {
                result.append(first);
            } else if (i == 2) {
                result.append(" ").append(second);
            } else {
                BigInteger next = first.add(second);
                first = second;
                second = next;
                result.append(" ").append(next);
            }
            i++;
        } while (i <= count);

        System.out.println("Последовательность: " + result);

        in.close();
    }
}
