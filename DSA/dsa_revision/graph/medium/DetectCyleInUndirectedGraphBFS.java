package dsa_revision.graph.medium;
import java.util.LinkedList;
import java.util.Queue;

class Pair {

  int parent, node;

  Pair(int n, int p) {
    this.node = n;
    this.parent = p;
  }
}

public class DetectCyleInUndirectedGraph {

  boolean bfs(
    ArrayList<ArrayList<Integer>> adj,
    int i,
    boolean vis[],
    Queue<Pair> q
  ) {
    q.offer(new Pair(i, -1));
    vis[i] = true;

    while (!q.isEmpty()) {
      Pair p = q.poll();
      for (int n : adj.get(p.node)) {
        if (!vis[n]) {
          vis[n] = true;
          q.offer(new Pair(n, p.node));
        } else if (p.parent != n) {
          return true;
        }
      }
    }
    return false;
  }

  public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
    Queue<Pair> q = new LinkedList<>();
    boolean vis[] = new boolean[adj.size()];

    for (int i = 0; i < adj.size(); i++) {
      //!vis[i] dont miss this ever
      if (!vis[i] && dfs(adj, i, vis, q) == true) {
        return true;
      }
    }

    return false;
  }
}
