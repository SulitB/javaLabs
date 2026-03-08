package lr0;

import java.util.Random;
import java.util.Scanner;

public class Example {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(10) + 1; // число от 1 до 10
        int attempts = 3;

        System.out.println("Игра \"Угадай число\"");
        System.out.println("Я загадал число от 1 до 10.");
        System.out.println("У тебя есть 3 попытки.");

        while (attempts > 0) {
            System.out.print("Введите число: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Ошибка: нужно ввести именно целое число.");
                scanner.next(); // удаляем неверный ввод
                continue;
            }

            int userNumber = scanner.nextInt();

            if (userNumber < 1 || userNumber > 10) {
                System.out.println("Ошибка: число должно быть от 1 до 10.");
                continue;
            }

            if (userNumber == secretNumber) {
                System.out.println("Победа! Ты угадал число: " + secretNumber);
                return;
            } else if (userNumber < secretNumber) {
                System.out.println("Загаданное число больше.");
            } else {
                System.out.println("Загаданное число меньше.");
            }

            attempts--;
            System.out.println("Осталось попыток: " + attempts);
        }

        System.out.println("Ты проиграл. Загаданное число было: " + secretNumber);
    }
}