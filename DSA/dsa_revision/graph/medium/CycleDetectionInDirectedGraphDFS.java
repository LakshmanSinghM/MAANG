package dsa_revision.graph.medium;

import java.util.LinkedList;
import java.util.Queue;

public class CycleDetectionInDirectedGraphDFS {

  boolean dfs(
    int node,
    ArrayList<ArrayList<Integer>> adj,
    boolean vis[],
    boolean pathvis[]
  ) {
    vis[node] = true;
    pathvis[node] = true;

    for (int n : adj.get(node)) {
      if (!vis[n]) {
        if (dfs(n, adj, vis, pathvis) == true) return true;
      } else if (pathvis[n]) return true;
    }
    pathvis[node] = false;
    return false;
  }

  public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
    int m = adj.size();
    boolean vis[] = new boolean[m];
    boolean pathvis[] = new boolean[m];

    for (int i = 0; i < m; i++) {
      if (!vis[i] && dfs(i, adj, vis, pathvis) == true) return true;
    }
    return false;
  }
}
