package lr9;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Example7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите N: ");
        int n = scanner.nextInt();

        long startArray = System.nanoTime();
        int winnerArray = josephusArrayList(n);
        long endArray = System.nanoTime();

        long startLinked = System.nanoTime();
        int winnerLinked = josephusLinkedList(n);
        long endLinked = System.nanoTime();

        System.out.println("Победитель (ArrayList): " + winnerArray);
        System.out.println("Время ArrayList: " + (endArray - startArray) + " нс");

        System.out.println("Победитель (LinkedList): " + winnerLinked);
        System.out.println("Время LinkedList: " + (endLinked - startLinked) + " нс");

        System.out.println("\nОбычно LinkedList быстрее при частых удалениях из середины,");
        System.out.println("но из-за последовательного доступа по индексу выигрыш может быть не всегда очевиден.");
    }

    static int josephusArrayList(int n) {
        List<Integer> people = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            people.add(i);
        }

        int index = 0;
        while (people.size() > 1) {
            index = (index + 1) % people.size();
            people.remove(index);
        }
        return people.get(0);
    }

    static int josephusLinkedList(int n) {
        List<Integer> people = new LinkedList<>();
        for (int i = 1; i <= n; i++) {
            people.add(i);
        }

        int index = 0;
        while (people.size() > 1) {
            index = (index + 1) % people.size();
            people.remove(index);
        }
        return people.get(0);
    }
}
