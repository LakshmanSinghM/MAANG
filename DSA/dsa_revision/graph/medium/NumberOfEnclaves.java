package dsa_revision.graph.medium;
// https://leetcode.com/problems/number-of-enclaves/description/

class Pair {
    int r, c;

    Pair(int r, int c) {
        this.r = r;
        this.c = c;
    }
}

class NumberOfEnclaves {

    void fillInQ(Queue<Pair> q, int n, int rowOrCol, boolean fillRow, boolean vis[][], int[][] grid) {
        for (int i = 0; i < n; i++) {

            if (fillRow) {
                if (fillRow && !vis[rowOrCol][i] && grid[rowOrCol][i] == 1) {
                    vis[rowOrCol][i] = true;
                    q.offer(new Pair(rowOrCol, i));
                }
            } else {
                if (!vis[i][rowOrCol] && grid[i][rowOrCol] == 1) {
                    vis[i][rowOrCol] = true;
                    q.offer(new Pair(i, rowOrCol));
                }
            }
        }
    }

    public int numEnclaves(int[][] grid) {

        int m = grid.length, n = grid[0].length;
        boolean vis[][] = new boolean[m][n];
        Queue<Pair> q = new LinkedList<>();

        fillInQ(q, n, 0, true, vis, grid);
        fillInQ(q, n, m - 1, true, vis, grid);
        fillInQ(q, m, 0, false, vis, grid);
        fillInQ(q, m, n - 1, false, vis, grid);

        System.out.println(q.size());

        while (!q.isEmpty()) {
            Pair p = q.poll();
            int idx[][] = { { p.r, p.c - 1 }, { p.r, p.c + 1 }, { p.r - 1, p.c }, { p.r + 1, p.c } };

            for (int i = 0; i < idx.length; i++) {
                int iRow = idx[i][0];
                int iCol = idx[i][1];
                if (iRow >= 0 && iRow < m && iCol >= 0 && iCol < n && !vis[iRow][iCol] && grid[iRow][iCol] == 1) {
                    vis[iRow][iCol] = true;
                    q.offer(new Pair(iRow, iCol));
                }
            }
        }
        int cnt = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (!vis[i][j] && grid[i][j] == 1)
                    cnt++;
            }
        }
        return cnt;
    }
}