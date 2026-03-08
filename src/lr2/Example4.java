package lr2;

import java.util.Scanner;

public class Example4 {

    public static void main(String[] args) {
        var in = new Scanner(System.in);

        var value = in.nextByte();

        if (value >= 5 && value <= 10) {
            System.out.println("The number is in the range [5, 10]");
        } else {
            System.out.println("The number is not in the range [5, 10]");
        }

        in.close();
    }
}
