package dsa_revision.graph.hard;

public class FindEventualSafeStates {

    public List<Integer> eventualSafeNodes(int[][] graph) {
        return topoSortBFS(graph);
    }

    List<Integer> topoSortBFS(int[][] graph) {
        int m = graph.length;
        Set<Integer> topo = new TreeSet<>(); // instead of this create the same size array and have 1 whicjever degree becomes 1
        int indegree[] = new int[m];
        Queue<Integer> q = new LinkedList<>();

        List<List<Integer>> adjRev = new ArrayList<>();
        for (int i = 0; i < m; i++)
            adjRev.add(new ArrayList<>());

        for (int i = 0; i < m; i++) {
            //just reverse here
            for (int n : graph[i]) {
                adjRev.get(n).add(i);
                indegree[i]++;
            }
        }

        for (int i = 0; i < m; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }
        System.out.println(q);

        while (!q.isEmpty()) {
            int node = q.poll();
            // System.out.println("The node came with 0 degree " + node);
            topo.add(node);
            for (int tNode : adjRev.get(node)) {
                indegree[tNode]--;
                if (indegree[tNode] == 0)
                    q.offer(tNode);
            }
        }
        List<Integer> nodes = new ArrayList<>(topo);
        return nodes;
    }

  public static void main(String[] args) {
    // in prgress
    // in progress stuff due to santa 
  }
}
