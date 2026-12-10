import java.util.*;

public class Main {

    static int[] dr = {-1, 0, 1, 0};
    static int[] dc = {0, 1, 0, -1};

    static int n, m, r, c;

    static boolean[][] map;
    static boolean[][][] visited;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();
        r = sc.nextInt();
        c = sc.nextInt();

        int count = 0;

        map = new boolean[n][n];
        visited = new boolean[m + 1][n][n];

        check(r - 1, c - 1, 0);

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(map[i][j]) count++;
            }
        }

        System.out.println(count);
    }

    public static void check(int r, int c, int time) {

        if(visited[time][r][c]) return;

        visited[time][r][c] = true;
        map[r][c] = true;

        if(time == m) return;

        time++;

        check(r, c, time);

        for(int d = 0; d < 4; d++) {
            int nr = r + dr[d] * (int)(Math.pow(2.0, (double)time - 1));
            int nc = c + dc[d] * (int)(Math.pow(2.0, (double)time - 1));

            if(nr >= n || nc >= n || nr < 0 || nc < 0)
                continue;

            check(nr, nc, time);
        }
    }
}