package lr2;

import java.math.BigInteger;
import java.util.Scanner;

public class Example2 {

    public static void main(String[] args) {
        var in = new Scanner(System.in);

        var value = in.nextBigInteger();

        if (value.mod(BigInteger.valueOf(5)).equals(BigInteger.valueOf(2))
                && value.mod(BigInteger.valueOf(7)).equals(BigInteger.valueOf(1))) {
            System.out.println("The number satisfies the criteria");
        } else {
            System.out.println("The number does not satisfy the criteria");
        }

        in.close();
    }
}
