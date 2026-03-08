package timus;

import java.util.Scanner;

public class Task1228 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long s = sc.nextLong();

        long[] d = new long[n];
        for (int i = 0; i < n; i++) {
            d[i] = sc.nextLong();
        }

        StringBuilder out = new StringBuilder();

        long k1 = s / d[0] - 1;
        out.append(k1);

        for (int i = 1; i < n; i++) {
            long ki = d[i - 1] / d[i] - 1;
            out.append(' ').append(ki);
        }

        System.out.println(out);
    }
}
