import java.util.Scanner;

public class Expl10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите первое число: ");
        int first = scanner.nextInt();

        System.out.print("Введите второе число: ");
        int second = scanner.nextInt();

        int sum = first + second;
        int diff = first - second;

        System.out.println("Сумма: " + sum + ", разность: " + diff + ".");

        scanner.close();
    }
}
