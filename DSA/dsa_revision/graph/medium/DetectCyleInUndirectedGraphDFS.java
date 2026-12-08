package dsa_revision.graph.medium;

// https://www.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1

import java.util.LinkedList;
import java.util.Queue;

class Pair {

  int parent, node;

  Pair(int n, int p) {
    this.node = n;
    this.parent = p;
  }
}

public class DetectCyleInUndirectedGraphDFS {

  boolean dfs(
    ArrayList<ArrayList<Integer>> adj,
    int node,
    boolean vis[],
    Pair p
  ) {
    vis[node] = true;

    for (int n : adj.get(node)) {
      if (!vis[n]) {
        if (dfs(adj, n, vis, new Pair(n, node)) == true) {
          return true;
        }
      } else if (p.parent != n) {
        return true;
      }
    }
    return false;
  }

  public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
    boolean vis[] = new boolean[adj.size()];

    for (int i = 0; i < adj.size(); i++) {
      if (!vis[i] && dfs(adj, i, vis, new Pair(i, -1)) == true) {
        return true;
      }
    }

    return false;
  }

  public static void main(String[] args) {}
}
