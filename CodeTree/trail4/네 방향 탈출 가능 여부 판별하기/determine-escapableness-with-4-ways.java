import java.util.*;

public class Main {

    static int[] dr = {-1, 0, 1, 0};
    static int[] dc = {0, 1, 0, -1};
    static int n, m;

    static boolean[][] visited;
    static int[][] grid;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        grid = new int[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                grid[i][j] = sc.nextInt();

        visited = new boolean[n][m];

        System.out.println(bfs(0, 0));

    }

    public static int bfs(int r, int c) {

        visited[r][c] = true;

        Queue<int[]> q = new LinkedList<>();
        q.add(new int[] {r, c});

        while(!q.isEmpty()) {
            int size = q.size();
            for(int i=0; i<size; i++) {
                int[] curr = q.poll();

                if(curr[0] == n - 1 && curr[1] == m - 1) return 1;

                for(int d=0; d<4; d++) {
                    int nr = curr[0] + dr[d];
                    int nc = curr[1] + dc[d];

                    if(nr < 0 || nc < 0 || nr >= n || nc >= m) continue;
                    if(visited[nr][nc]) continue;
                    if(grid[nr][nc] == 0) continue;

                    q.add(new int[] {nr, nc});
                    visited[nr][nc] = true;
                }
            }
        }

        return 0;
    }
}