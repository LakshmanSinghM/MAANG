package dsa_revision.graph.hard;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

public class TopoSortAlgo {

  static void dfs(
    List<List<Integer>> adj,
    boolean vis[],
    int node,
    Stack<Integer> stack
  ) {
    vis[node] = true;

    for (int n : adj.get(node)) {
      if (!vis[n]) {
        dfs(adj, vis, n, stack);
      }
    }
    stack.push(node);
  }

  public static void main(String[] args) {
    List<List<Integer>> adj = new ArrayList<>();
    boolean vis[] = new boolean[adj.size()];
    Stack<Integer> stack = new Stack<>();

    for (int i = 0; i < adj.size(); i++) {
      if (!vis[i]) {
        dfs(adj, vis, i, stack);
      }
    }

    List<Integer> topoList = new LinkedList<>();
    while (!stack.isEmpty()) topoList.add(stack.pop());

    System.out.println(topoList);
  }
}
