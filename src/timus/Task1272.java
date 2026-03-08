package timus;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Task1272 {
    static class DSU {
        int[] p, r;

        DSU(int n) {
            p = new int[n + 1];
            r = new int[n + 1];
            for (int i = 1; i <= n; i++) p[i] = i;
        }

        int find(int x) {
            if (p[x] != x) p[x] = find(p[x]);
            return p[x];
        }

        void union(int a, int b) {
            a = find(a);
            b = find(b);
            if (a == b) return;
            if (r[a] < r[b]) {
                p[a] = b;
            } else if (r[a] > r[b]) {
                p[b] = a;
            } else {
                p[b] = a;
                r[a]++;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();
        int m = sc.nextInt();

        DSU dsu = new DSU(n);

        for (int i = 0; i < k; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            dsu.union(a, b);
        }

        // Мосты читаем, но для ответа они не нужны
        for (int i = 0; i < m; i++) {
            sc.nextInt();
            sc.nextInt();
        }

        Set<Integer> comps = new HashSet<>();
        for (int i = 1; i <= n; i++) {
            comps.add(dsu.find(i));
        }

        System.out.println(comps.size() - 1);
    }
}
