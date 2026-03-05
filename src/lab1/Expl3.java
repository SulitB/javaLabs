import java.util.Scanner;

public class Expl3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите день недели: ");
        String weekday = scanner.next();

        System.out.print("Введите месяц: ");
        String month = scanner.next();

        System.out.print("Введите дату (номер дня): ");
        int dayOfMonth = scanner.nextInt();

        System.out.println("Сегодня " + weekday + ", " + dayOfMonth + " " + month + ".");

        scanner.close();
    }
}
