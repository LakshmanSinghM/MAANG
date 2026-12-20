package dsa_revision.graph.hard;

// https://leetcode.com/problems/course-schedule-ii/description/

import java.util.LinkedList;
import java.util.Queue;

public class TopologicalSortCourseScheduleII {

    private int[] topoSortUsingKahnBFSCycleDetection(int V, int m, int [][] pre){
    List<List<Integer>> adj = new LinkedList<>();
    Queue<Integer>q = new LinkedList<>();
    int indegree[] = new int[V];
    int topo[] =new int[V];
    int k =0;

    for(int i=0; i<V; i++) adj.add(new LinkedList<>());

    for(int i=0; i<m; i++)
      adj.get(pre[i][1]).add(pre[i][0]);

      for(int i=0; i<V; i++){
        for(int node : adj.get(i)) indegree[node]++;
      }

      for(int i=0; i<V; i++){
        if(indegree[i]==0) q.offer(i);
      }

      while(!q.isEmpty()){
        int node = q.poll();
        topo[k++]=node;

        for(int tNode : adj.get(node)){
            indegree[tNode]--;
            if(indegree[tNode]==0) q.offer(tNode);
        }
      }

      if(k==V) return topo;
      return new int[]{};
     
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {
     int V = numCourses;
     int m = prerequisites.length;
     return topoSortUsingKahnBFSCycleDetection(V,m,prerequisites);
    }
    
    public static void main(String[] args) {
        
    }
}