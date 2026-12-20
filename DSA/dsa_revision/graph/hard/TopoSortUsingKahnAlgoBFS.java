package dsa_revision.graph.hard;
// https://www.geeksforgeeks.org/problems/topological-sort/1

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;
 
public class TopoSortUsingKahnAlgoBFS {

  static List<Integer> bfsTopoSort(
    List<List<Integer>> adj,
    int indegree[],
    int n
  ) {
    for (int i = 0; i < n; i++) {
      for (int node : adj.get(i)) {
        indegree[node]++;
      }
    }

    Queue<Integer> q = new LinkedList<>();
    List<Integer> topo = new LinkedList<>();

    for (int i = 0; i < n; i++) {
      if (indegree[i] == 0) q.offer(i);
    }

    while (!q.isEmpty()) {
      int node = q.poll();
      topo.add(node);

      for (int tNode : adj.get(node)) {
        indegree[tNode]--;
        if (indegree[tNode] == 0) q.offer(tNode);
      }
    }

    return topo;
  }

  public static void main(String[] args) {
    List<List<Integer>> adj = new ArrayList<>();
    int indegree[] = new int[adj.size()];
    bfsTopoSort(adj, indegree, adj.size());
  }
}
