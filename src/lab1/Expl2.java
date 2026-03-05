import java.util.Scanner;

public class Expl2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите имя: ");
        String name = scanner.next();

        System.out.print("Введите возраст: ");
        int age = scanner.nextInt();

        System.out.println("Пользователь " + name + ", возраст " + age + ".");

        scanner.close();
    }
}
