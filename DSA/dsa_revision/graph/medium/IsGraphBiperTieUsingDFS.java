package dsa_revision.graph.medium;

public class IsGraphBiperTieUsingDFS {

  boolean dfs(int[][] graph, int node, int replaceColor, int[] color) {
    color[node] = replaceColor;

    for (int n : graph[node]) {
      if (color[n] == 0) {
        if (
          dfs(graph, n, replaceColor == 1 ? 2 : 1, color) == false
        ) return false;
      } else if (color[n] == color[node]) return false;
    }
    return true;
  }

  public boolean isBipartite(int[][] graph) {
    int m = graph.length;
    int[] color = new int[m];

    for (int i = 0; i < m; i++) {
      if (color[i] == 0 && dfs(graph, i, 1, color) == false) return false;
    }
    return true;
  }

  public static void main(String[] args) {}
}
