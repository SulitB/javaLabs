package lr9;

import java.util.Scanner;

public class Example1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите начальное x для примеров 1-3: ");
        int x = scanner.nextInt();

        System.out.println("\nПример 1: последовательность");
        example1(x);

        System.out.println("\nПример 2: последовательность в обратном порядке");
        example2(x);

        System.out.println("\nПример 3: вывод до и после рекурсивного вызова");
        example3(x);

        System.out.print("\nВведите n для факториала: ");
        int n = scanner.nextInt();
        System.out.println("Факториал(" + n + ") = " + factorial(n));

        System.out.print("\nВведите номер числа Фибоначчи: ");
        int fibN = scanner.nextInt();
        System.out.println("fib(" + fibN + ") = " + fibonacci(fibN));

        System.out.println("\nОбход дерева рекурсивных вызовов Fibonacci:");
        fibonacciTrace(fibN, 0);
    }

    // Пример 1
    static void example1(int x) {
        if (x < 0 || x >= 20) {
            return;
        }
        System.out.print(x + " ");
        example1(2 * x + 1);
    }

    // Пример 2
    static void example2(int x) {
        if (x < 0 || x >= 20) {
            return;
        }
        example2(2 * x + 1);
        System.out.print(x + " ");
    }

    // Пример 3
    static void example3(int x) {
        if (x < 0 || x >= 20) {
            return;
        }
        System.out.println("До рекурсии: x = " + x);
        example3(2 * x + 1);
        System.out.println("После рекурсии: x = " + x);
    }

    // Пример 4
    static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n должно быть >= 0");
        }
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    // Пример 5
    static long fibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n должно быть >= 0");
        }
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Дополнительно: обход дерева рекурсивных вызовов
    static long fibonacciTrace(int n, int depth) {
        String indent = "  ".repeat(depth);
        System.out.println(indent + "fib(" + n + ")");

        if (n == 0) {
            System.out.println(indent + "return 0");
            return 0;
        }
        if (n == 1) {
            System.out.println(indent + "return 1");
            return 1;
        }

        long a = fibonacciTrace(n - 1, depth + 1);
        long b = fibonacciTrace(n - 2, depth + 1);
        long result = a + b;

        System.out.println(indent + "return " + result + " for fib(" + n + ")");
        return result;
    }
}