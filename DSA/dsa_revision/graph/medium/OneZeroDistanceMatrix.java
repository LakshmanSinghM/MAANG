package dsa_revision.graph.medium;

class Trie {
    int r, c, dis;

    Trie(int r, int c, int dis) {
        this.r = r;
        this.c = c;
        this.dis = dis;
    }
}

// dpoig it 

class OneZeroDistanceMatrix {

    // void bfs()

    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        boolean vis[][] = new boolean[m][n];
        int[][] res = new int[m][n];
        Queue<Trie> q = new LinkedList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 0 && !vis[i][j]) {
                    vis[i][j] = true;
                    q.offer(new Trie(i, j, 0));
                }
            }
        }

        while (!q.isEmpty()) {
            Trie t = q.poll();
            res[t.r][t.c] = t.dis;

            int idx[][] = { { t.r, t.c + 1 }, { t.r, t.c - 1 }, { t.r - 1, t.c }, { t.r + 1, t.c } };
            for (int i = 0; i < idx.length; i++) {
                int iRow = idx[i][0];
                int iCol = idx[i][1];

                if (iRow >= 0 && iRow < m && iCol >= 0 && iCol < n && !vis[iRow][iCol]) {
                    //&& mat[iRow][iCol]==1 not needed as vis is doing that
                    vis[iRow][iCol] = true;
                    q.offer(new Trie(iRow, iCol, t.dis + 1));
                }
            }
        }
        return res;

    }

}