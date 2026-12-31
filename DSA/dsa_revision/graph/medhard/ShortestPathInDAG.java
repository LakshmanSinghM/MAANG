package dsa_revision.graph.hard;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Pair {

  int v, wt;

  Pair(int node, int weight) {
    v = node;
    wt = weight;
  }
}

class ShortestPathInDAG {

  void dfsTopoSort(
    int node,
    List<List<Pair>> adj,
    boolean vis[],
    Stack<Integer> topo
  ) {
    vis[node] = true;

    for (Pair p : adj.get(node)) {
      int n = p.v;
      if (!vis[n]) {
        dfsTopoSort(n, adj, vis, topo);
      }
    }
    topo.push(node);
  }

  public ArrayList<Integer> shortestPath(int V, int[][] edges) {
    List<List<Pair>> adj = new ArrayList<>();
    boolean vis[] = new boolean[V];
    Stack<Integer> topo = new Stack<>();
    ArrayList<Integer> dis = new ArrayList<>();

    for (int i = 0; i < V; i++) {
      adj.add(new ArrayList<>());
      dis.add(Integer.MAX_VALUE);
    }
    dis.set(0, 0);

    for (int[] arr : edges) {
      int u = arr[0],
        v = arr[1],
        wt = arr[2];
      adj.get(u).add(new Pair(v, wt));
    }

    for (int i = 0; i < V; i++) {
      if (!vis[i]) {
        dfsTopoSort(i, adj, vis, topo);
      }
    }

    while (!topo.isEmpty()) {
      int node = topo.pop();
      if (dis.get(node) == Integer.MAX_VALUE) continue;

      for (Pair tp : adj.get(node)) {
        int v = tp.v,
          wt = tp.wt;

        if ((dis.get(node) + wt) < dis.get(v)) {
          dis.set(v, dis.get(node) + wt);
        }
      }
    }

    for (int i = 0; i < V; i++) {
      if (dis.get(i) == Integer.MAX_VALUE) {
        dis.set(i, -1);
      }
    }

    return dis;
  }

  //need revision for this - revison done
}
