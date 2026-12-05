package dsa_revision.graph.medium;


public class IsGraphBiperTie{
    boolean bfs(int[][] graph, int index, Queue<Integer> q, int[] color) {
        q.offer(index); // imp here coz, what if the index 0 elements length is 0
        color[index] = 1;

        while (!q.isEmpty()) {
            Integer node = q.poll();

            for (int i : graph[node]) {
                if (color[i] == 0) {
                    color[i] = color[node] == 1 ? 2 : 1;
                    q.offer(i);
                } else if (color[i] == color[node])
                    return false;
            }
        }
        return true;
    }

    public boolean isBipartite(int[][] graph) {
        int m = graph.length;
        int[] color = new int[m];
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < m; i++) {
            if (color[i] == 0 && bfs(graph, i, q, color) == false)
                return false;
        }
        return true;
    }
    public static void main(String[] args) {
        
    }
}