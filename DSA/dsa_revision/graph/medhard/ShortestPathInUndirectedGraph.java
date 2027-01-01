package dsa_revision.graph.hard;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// https://www.geeksforgeeks.org/problems/shortest-path-in-undirected-graph-having-unit-distance/1

class Pair {

  int node, weight;

  Pair(int node, int weight) {
    this.node = node;
    this.weight = weight;
  }
}

public class ShortestPathInUndirectedGraph {

        public int shortestPath(ArrayList<ArrayList<Integer>> adj, int src, int dest) {
        
        int dis[] = new int[adj.size()];
        
        for(int i=0; i<dis.length; i++) dis[i] = Integer.MAX_VALUE;
        
        dis[src]=0;
        
        Queue<Integer> q = new LinkedList<>();
        q.offer(src);
        
        while(!q.isEmpty()){
            int node = q.poll();
            
            for(int n : adj.get(node)){
                
                if(dis[node]==Integer.MAX_VALUE) continue;
                
                if(dis[node]+1 < dis[n]){
                    dis[n] = dis[node]+1;
                    q.offer(n);
                }
            }
        }
        
        for(int i=0; i<dis.length; i++){
            if(dis[i]==Integer.MAX_VALUE) dis[i] =-1;
        }
        
        return dis[dest];
    }

  public static void main(String[] args) {
  // in progress 
  }
}
