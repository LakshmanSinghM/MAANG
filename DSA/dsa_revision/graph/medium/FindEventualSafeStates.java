package dsa_revision.graph.medium;

public class FindEventualSafeStates {

  boolean dfs(int node, boolean vis[], boolean[] vispath, boolean checked[], int[][] graph) {
        vis[node] = true;
        vispath[node] = true;
        checked[node] = false;

        for (int n : graph[node]) {
            if (!vis[n]) {
                if (dfs(n, vis, vispath, checked, graph) == true) {
                    checked[n] = false;
                    return true;
                }
            } else if (vispath[n]) {
                checked[n] = false; //if cycle or part of the cycle
                return true;
            }
        }
        checked[node] = true;
        vispath[node] = false;
        return false;
    }

    public List<Integer> eventualSafeNodes(int[][] graph) {
        int m = graph.length;
        List<Integer> nodes = new ArrayList<>();
        boolean vis[] = new boolean[m];
        boolean[] vispath = new boolean[m];
        boolean checked[] = new boolean[m];

        for (int i = 0; i < m; i++) {
            dfs(i, vis, vispath, checked, graph);
        }

        for (int i = 0; i < m; i++) {
            if (checked[i])
                nodes.add(i);
        }
        return nodes;
    }

  public static void main(String[] args) {
    // posting for the home and travelling 
    //travelling from MUM to BPL
  }
}
