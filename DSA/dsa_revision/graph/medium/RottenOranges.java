package dsa_revision.graph.medium;

// https://leetcode.com/problems/rotting-oranges/

class Trie {

  int r, c, cost;

  Trie(int r, int c, int cos) {
    this.r = r;
    this.c = c;
    this.cost = cos;
  }
}

public class RottenOranges {

  public int orangesRotting(int[][] grid) {
    int m = grid.length,
      n = grid[0].length,
      cnt = 0;
    boolean[][] vis = new boolean[m][n];
    Queue<Trie> q = new LinkedList<>();

    for (int i = 0; i < m; i++) {
      for (int j = 0; j < n; j++) {
        if (grid[i][j] == 2 && !vis[i][j]) {
          vis[i][j] = true;
          q.offer(new Trie(i, j, 0));
        }
      }
    }

    while (!q.isEmpty()) {
      Trie t = q.poll();
      int[][] idx = {
        { t.r, t.c + 1 },
        { t.r, t.c - 1 },
        { t.r - 1, t.c },
        { t.r + 1, t.c },
      };
      for (int i = 0; i < idx.length; i++) {
        int iRow = idx[i][0];
        int iCol = idx[i][1];
        if (
          iRow >= 0 &&
          iRow < m &&
          iCol >= 0 &&
          iCol < n &&
          !vis[iRow][iCol] &&
          grid[iRow][iCol] == 1
        ) {
          vis[iRow][iCol] = true;
          grid[iRow][iCol] = 2;
          q.offer(new Trie(iRow, iCol, t.cost + 1));
          cnt = Math.max(cnt, t.cost + 1);
        }
      }
    }

    for (int i = 0; i < m; i++) {
      for (int j = 0; j < n; j++) {
        if (grid[i][j] == 1) {
          return -1;
        }
      }
    }
    return cnt;
  }
}
