import java.time.Year;
import java.util.Scanner;

public class Expl7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите возраст: ");
        int age = scanner.nextInt();

        int currentYear = Year.now().getValue();
        int birthYear = currentYear - age;

        System.out.println("Год рождения: " + birthYear + ".");

        scanner.close();
    }
}
