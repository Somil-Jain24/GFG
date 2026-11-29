import java.util.*;

class Solution {
    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        if (u == v) {
            return 0;
        }

        int n = adj.size();
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new ArrayDeque<>();

        visited[u] = true;
        queue.offer(u);

        int edges = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            edges++;

            for (int i = 0; i < levelSize; i++) {
                int curr = queue.poll();

                for (int neighbor : adj.get(curr)) {
                    if (neighbor == v) {
                        return edges;
                    }
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.offer(neighbor);
                    }
                }
            }
        }

        return -1;
    }
}