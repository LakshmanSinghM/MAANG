package dsa_revision.graph.hard;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// https://leetcode.com/problems/all-paths-from-source-to-target/

public class AllPathsFromSourceToDestination { 

    void dfs(int node, int des, int[][] graph, List<Integer> list, List<List<Integer>> lists, boolean vis[]) {
        list.add(node);
        if (node == des) {
            // add the list here 
            System.out.println(node + " " + list);
            lists.add(new ArrayList<>(list));
            return;
        }

        for (int n : graph[node]) {
            dfs(n, des, graph, list, lists, vis);
            // jitne deep gye utne upar aao
            // keep removing until we reach to last node/prev node to explore more paths
            list.removeLast();
        }
    }

    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        // once returning make them unvisited 
        // use dfs 
        List<Integer> list = new ArrayList<>();
        List<List<Integer>> lists = new ArrayList<>();
        int N = graph.length - 1;
        boolean vis[] = new boolean[N];
        dfs(0, N, graph, list, lists, vis);
        return lists;
    }

    // user BFS also we can do by performing or having the pair and list concept coming from where and get the list of parent and then add the current keep doing this and the put in the ans

  public static void main(String[] args) {
    // all nodes from the source to destination are in the progress
  }

}