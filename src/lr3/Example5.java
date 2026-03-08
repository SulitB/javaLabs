package lr3;

import java.util.Scanner;

public class Example5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите количество чисел для суммы: ");
        int count = in.nextInt();

        if (count <= 0) {
            System.out.println("Количество должно быть больше нуля.");
            in.close();
            return;
        }

        int sum = 0;
        int found = 0;
        StringBuilder numbers = new StringBuilder();

        for (int i = 1; found < count; i++) {
            if (i % 5 == 2 || i % 3 == 1) {
                if (found > 0) {
                    numbers.append(" ");
                }
                numbers.append(i);
                sum += i;
                found++;
            }
        }

        System.out.println("Числа: " + numbers);
        System.out.println("Сумма: " + sum);

        in.close();
    }
}
