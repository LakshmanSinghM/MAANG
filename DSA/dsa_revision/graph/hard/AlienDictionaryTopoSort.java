package dsa_revision.graph.hard;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// https://leetcode.com/problems/alien-dictionary/

public class AlienDictionaryTopoSort {

    boolean dfs(List<List<Integer>> adj, boolean vis[], int node,
              Stack<Integer> topo, boolean pathvis[]) {

    vis[node] = true;
    pathvis[node] = true;

    for (int n : adj.get(node)) {
      if (!vis[n]) {
        if (dfs(adj, vis, n, topo, pathvis) == true) {
          return true;
        }
      } else if (pathvis[n])
        return true;
    }

    topo.push(node);
    pathvis[node] = false;
    return false;
  }

  public String findOrder(String[] words) {

    List<List<Integer>> adj = new LinkedList<>();
    boolean present[] = new boolean[26];
    boolean vis[] = new boolean[26];
    boolean pathvis[] = new boolean[26];
    Stack<Integer> topo = new Stack<>();
    int totalV = 0;

    for (int i = 0; i < 26; i++)
      adj.add(new LinkedList<>());

    for (int i = 0; i < words.length; i++) {
      for (char c : words[i].toCharArray()) {
        if (!present[c - 'a']) {
          present[c - 'a'] = true;
          totalV++; // track this to keep track of the detect cycle if needed
        }
      }
    }

    for (int i = 0; i < words.length - 1; i++) {
      String t1 = words[i];
      String t2 = words[i + 1];
      
      //its most probablby
      if (t1.length() > t2.length() && 
          t1.startsWith(t2)) {
          return "";
      }
      
      for (int c = 0; c < Math.min(t1.length(), t2.length()); c++) {
        if (t1.charAt(c) != t2.charAt(c)) {
          adj.get(t1.charAt(c) - 'a').add(t2.charAt(c) - 'a');
          break;
        }
      }
    }

    // System.out.println(adj);

    for (int i = 0; i < vis.length; i++) {
      if (present[i] && !vis[i]) {
        if (dfs(adj, vis, i, topo, pathvis) == true)
          return "";
      }
    }

    StringBuilder sb = new StringBuilder();
    //  System.out.println(topo);

    // detect cycle here using the topo size and our counter
    if (topo.size() < totalV)
      return ""; //  not cycle else cycle
    while (!topo.isEmpty())
      sb.append((char)(topo.pop() + 'a'));

    return sb.toString();
  }

  public static void main(String[] args) {
    // in progress
  }
}