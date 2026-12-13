
class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();

        boolean[] visited = new boolean[n];
        int[] pathIndex = new int[n];

        Arrays.fill(pathIndex, -1);

        int ans = -1;

        for (int i = 0; i < n; i++) {

            if (visited[i]) continue;

            ArrayList<Integer> path = new ArrayList<>();
            int curr = i;

            while (curr != -1 && !visited[curr]) {

                visited[curr] = true;
                pathIndex[curr] = path.size();

                path.add(curr);

                // Move to the next node
                if (adj.get(curr).isEmpty()) {
                    curr = -1;
                } else {
                    curr = adj.get(curr).get(0);
                }
            }

            // Cycle detected
            if (curr != -1 && pathIndex[curr] != -1) {
                int cycleLength = path.size() - pathIndex[curr];
                ans = Math.max(ans, cycleLength);
            }

            // Reset path indices for this traversal
            for (int node : path) {
                pathIndex[node] = -1;
            }
        }

        return ans;
    }
}
