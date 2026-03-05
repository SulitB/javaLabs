import java.time.Year;
import java.util.Scanner;

public class Expl6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите имя: ");
        String name = scanner.next();

        System.out.print("Введите год рождения: ");
        int birthYear = scanner.nextInt();

        int currentYear = Year.now().getValue();
        int age = currentYear - birthYear;

        System.out.println(name + ", ваш возраст " + age + ".");

        scanner.close();
    }
}
