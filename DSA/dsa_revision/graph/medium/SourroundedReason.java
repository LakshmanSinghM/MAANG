package dsa_revision.graph.medium;

// https://leetcode.com/problems/surrounded-regions/

class Pair {

  int r, c;

  Pair(int r, int c) {
    this.r = r;
    this.c = c;
  }
}

public class SourroundedReason {

  void fillInQ(
    int n,
    boolean fillRow,
    int rowOrCol,
    char[][] board,
    boolean vis[][],
    Queue<Pair> q
  ) {
    for (int i = 0; i < n; i++) {
      if (fillRow) {
        if (!vis[rowOrCol][i] && board[rowOrCol][i] == 'O') {
          q.offer(new Pair(rowOrCol, i));
          vis[rowOrCol][i] = true;
        }
      } else {
        if (!vis[i][rowOrCol] && board[i][rowOrCol] == 'O') {
          q.offer(new Pair(i, rowOrCol));
          vis[i][rowOrCol] = true;
        }
      }
    }
  }

  public void solve(char[][] board) {
    int m = board.length;
    int n = board[0].length;
    boolean[][] vis = new boolean[m][n];
    Queue<Pair> q = new LinkedList<>();

    fillInQ(n, true, 0, board, vis, q);
    fillInQ(n, true, m - 1, board, vis, q);
    fillInQ(m, false, 0, board, vis, q);
    fillInQ(m, false, n - 1, board, vis, q);

    while (!q.isEmpty()) {
      Pair p = q.poll();
      int idx[][] = {
        { p.r, p.c + 1 },
        { p.r, p.c - 1 },
        { p.r - 1, p.c },
        { p.r + 1, p.c },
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
          board[iRow][iCol] == 'O'
        ) {
          vis[iRow][iCol] = true;
          q.offer(new Pair(iRow, iCol));
        }
      }
    }

    for (int i = 0; i < m; i++) {
      for (int j = 0; j < n; j++) {
        if (!vis[i][j] && board[i][j] == 'O') {
          board[i][j] = 'X';
        }
      }
    }
  }
}
