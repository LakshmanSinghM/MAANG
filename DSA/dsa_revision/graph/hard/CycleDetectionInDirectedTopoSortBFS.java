package dsa_revision.graph.hard;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class CycleDetectionInDirectedTopoSortBFS {

  // topo dfs and bfs are in the progress kahn's and topo
 
  // we are deciding the cycle here using the topo sort bfs
  static boolean bfsTopoSortCycleDetection(List<List<Integer>> adj,int indegree[], int n ){

    for(int i=0; i<n; i++){
        for(int node: adj.get(i)){
            indegree[node]++;
        }
    }

    Queue<Integer> q = new LinkedList<>();
    List<Integer> topo = new LinkedList<>();

    for(int node : indegree){
        if(node==0) q.offer(node);
    }

    while(!q.isEmpty()){
        int node = q.poll();
        topo.add(node);

        for(int tNode : adj.get(node)){
            indegree[tNode]--;
            if(indegree[tNode]==0) q.add(tNode);
        }
    }
    // for doing the check of the size we can have a counter nothing else instread of the topo list
    if(topo.size()==n) return false; // here we need to think why this condition in DAG ( These all nodes can be processed only when there is not cycle in the graph or DAG)
   
    return true;
  }

  public static void main(String[] args) {
    List<List<Integer>> adj = new ArrayList<>();
    int indegree[] = new int[adj.size()];

   boolean isCyclePresent =  bfsTopoSortCycleDetection(adj, indegree,adj.size());
  }

}