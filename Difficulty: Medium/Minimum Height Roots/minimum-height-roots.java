class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();
        int[] degree = new int[V];

        Queue<Integer> q = new LinkedList<>();

        // Find all leaf nodes
        for (int i = 0; i < V; i++) {
            degree[i] = adj.get(i).size();

            if (degree[i] == 1) {
                q.offer(i);
            }
        }

        int remaining = V;

        // Remove leaves level by level
        while (remaining > 2) {

            int size = q.size();
            remaining -= size;

            for (int i = 0; i < size; i++) {

                int node = q.poll();

                for (int neighbor : adj.get(node)) {
                    degree[neighbor]--;

                    if (degree[neighbor] == 1) {
                        q.offer(neighbor);
                    }
                }
            }
        }

        // Remaining nodes are minimum height roots
        ArrayList<Integer> ans = new ArrayList<>();

        if (V == 1) {
            ans.add(0);
        } else {
            while (!q.isEmpty()) {
                ans.add(q.poll());
            }
        }

        return ans;
    }
}