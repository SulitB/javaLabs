import java.util.Scanner;

public class Expl4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите название месяца: ");
        String month = scanner.next();

        System.out.print("Введите количество дней в месяце: ");
        int days = scanner.nextInt();

        System.out.println(month + " содержит " + days + " дней.");

        scanner.close();
    }
}
