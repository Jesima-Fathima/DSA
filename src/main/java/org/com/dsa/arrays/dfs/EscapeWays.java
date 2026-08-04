package org.com.dsa.arrays.dfs;

import java.util.List;

public class EscapeWays {
    public static int EscapeWaysNaive(int N, List<List<Integer>> A) {
    if (A.get(0).get(0) == 1 || A.get(N - 1).get(N - 1) == 1) {
        return 0;
    }

    boolean[][] visited = new boolean[N][N];
    return dfs(0, 0, N, A, visited);
}

private static int dfs(int r, int c, int N, List<List<Integer>> A, boolean[][] visited) {

    if (r == N - 1 && c == N - 1) {
        return 1;
    }

    visited[r][c] = true;

    int[] dr = {-1, 1, 0, 0};
    int[] dc = {0, 0, -1, 1};

    int paths = 0;

    for (int i = 0; i < 4; i++) {
        int nr = r + dr[i];
        int nc = c + dc[i];

        if (nr >= 0 && nr < N &&
            nc >= 0 && nc < N &&
            !visited[nr][nc] &&
            A.get(nr).get(nc) == 0) {

            paths += dfs(nr, nc, N, A, visited);
        }
    }

    visited[r][c] = false; // backtrack
    return paths;
}
}
