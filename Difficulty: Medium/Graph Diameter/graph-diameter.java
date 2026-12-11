
class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        
        int n = adj.size();

        // First BFS: Find the farthest node from any node (0)
        int[] first = bfs(0, adj, n);

        // Second BFS: Find the farthest node from the node found above
        int[] second = bfs(first[0], adj, n);

        return second[1];
    }

    private int[] bfs(int src, ArrayList<ArrayList<Integer>> adj, int n) {
        
        boolean[] visited = new boolean[n];
        Queue<Integer> q = new LinkedList<>();

        q.add(src);
        visited[src] = true;

        int farthestNode = src;
        int distance = 0;

        while (!q.isEmpty()) {
            int size = q.size();

            while (size-- > 0) {
                int curr = q.poll();

                farthestNode = curr;

                for (int neighbour : adj.get(curr)) {
                    if (!visited[neighbour]) {
                        visited[neighbour] = true;
                        q.add(neighbour);
                    }
                }
            }

            if (!q.isEmpty()) {
                distance++;
            }
        }

        return new int[]{farthestNode, distance};
    }
}
