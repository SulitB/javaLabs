package timus;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Task1298 {
    static int n;
    static boolean[][] used;
    static int[] pathX;
    static int[] pathY;

    static final int[] dx = {-2, -2, -1, -1, 1, 1, 2, 2};
    static final int[] dy = {-1, 1, -2, 2, -2, 2, -1, 1};

    static class Move {
        int x, y, deg;
        Move(int x, int y, int deg) {
            this.x = x;
            this.y = y;
            this.deg = deg;
        }
    }

    static boolean inside(int x, int y) {
        return x >= 0 && x < n && y >= 0 && y < n;
    }

    static int degree(int x, int y) {
        int cnt = 0;
        for (int i = 0; i < 8; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];
            if (inside(nx, ny) && !used[nx][ny]) cnt++;
        }
        return cnt;
    }

    static boolean dfs(int x, int y, int step) {
        pathX[step] = x;
        pathY[step] = y;

        if (step == n * n - 1) return true;

        List<Move> moves = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];
            if (inside(nx, ny) && !used[nx][ny]) {
                moves.add(new Move(nx, ny, degree(nx, ny)));
            }
        }

        moves.sort((a, b) -> {
            if (a.deg != b.deg) return Integer.compare(a.deg, b.deg);
            if (a.y != b.y) return Integer.compare(a.y, b.y);
            return Integer.compare(a.x, b.x);
        });

        for (Move mv : moves) {
            used[mv.x][mv.y] = true;
            if (dfs(mv.x, mv.y, step + 1)) return true;
            used[mv.x][mv.y] = false;
        }

        return false;
    }

    static String cell(int x, int y) {
        char col = (char) ('a' + y);
        int row = x + 1;
        return "" + col + row;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();

        if (n == 1) {
            System.out.println("a1");
            return;
        }

        if (n <= 4) {
            System.out.println("IMPOSSIBLE");
            return;
        }

        used = new boolean[n][n];
        pathX = new int[n * n];
        pathY = new int[n * n];

        boolean found = false;

        // Пробуем разные стартовые клетки
        for (int sx = 0; sx < n && !found; sx++) {
            for (int sy = 0; sy < n && !found; sy++) {
                for (int i = 0; i < n; i++) {
                    Arrays.fill(used[i], false);
                }
                used[sx][sy] = true;
                if (dfs(sx, sy, 0)) {
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("IMPOSSIBLE");
            return;
        }

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < n * n; i++) {
            out.append(cell(pathX[i], pathY[i])).append('\n');
        }
        System.out.print(out);
    }
}
