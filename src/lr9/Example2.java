package lr9;

import java.util.Scanner;

public class Example2 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        int n = scanner.nextInt();

        if (n == 0) {
            System.out.println("Двоичное представление: 0");
        } else if (n < 0) {
            System.out.println("Двоичное представление: -" + toBinary(-n));
        } else {
            System.out.println("Двоичное представление: " + toBinary(n));
        }
    }

    static String toBinary(int n) {
        if (n == 0) {
            return "";
        }
        return toBinary(n / 2) + (n % 2);
    }
}
