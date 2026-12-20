package dsa_revision.graph.hard;

import java.util.LinkedList;
import java.util.Queue;

public class TopologicalSortCourseSchedule {
  // topo dfs and bfs are in the progress kahn's and topo



      boolean doesCycleExistTopoSortBFS(int[][] pre, int course) {
        // few things to notice here they are not saying you shoudl have finished u before v but they are saying you should    have finished v before u so adj[1] not 0
        int m = pre.length;
        List<List<Integer>> adj = new ArrayList<>();
        int indegree[] = new int[course];

        // here course/V is important factor 

        for (int i = 0; i < course; i++)
            adj.add(new ArrayList<>());

        for (int i = 0; i < m; i++) {
            int u = pre[i][0];
            int v = pre[i][1];
            adj.get(u).add(v);
        }

        System.out.println(adj);

        for (int i = 0; i < course; i++) {
            for (int node : adj.get(i)) {
                indegree[node]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < course; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }

        int cnt = 0;
        while (!q.isEmpty()) {
            int node = q.poll();
            cnt++;

            for (int tNode : adj.get(node)) {
                indegree[tNode]--;
                if (indegree[tNode] == 0)
                    q.offer(tNode);
            }
        }

        if (cnt == course)
            return false;
        return true;
    }

    // simple logic to check does the graph have a cycle if yes then i can't finish all the courses else i can 

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        boolean result = doesCycleExistTopoSortBFS(prerequisites, numCourses);
        return !result;
    }

  public static void main(String[] args) {
    
  }
}