class Solution {

    public ArrayList<Integer> shortestPath(
        ArrayList<ArrayList<ArrayList<Integer>>> adj,
        int src, int dest) {

        int V = adj.size();

        long[] dist = new long[V + 1];
        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[1], b[1])
        );

        // Dijkstra starting from destination
        dist[dest] = 0;
        pq.offer(new long[]{dest, 0});

        while (!pq.isEmpty()) {

            long[] curr = pq.poll();

            int u = (int) curr[0];
            long d = curr[1];

            if (d > dist[u]) continue;

            // IMPORTANT: 1-based vertex to 0-based index
            for (ArrayList<Integer> edge : adj.get(u - 1)) {

                int v = edge.get(0);
                int w = edge.get(1);

                if (dist[u] + w < dist[v]) {

                    dist[v] = dist[u] + w;
                    pq.offer(new long[]{v, dist[v]});
                }
            }
        }

        ArrayList<Integer> path = new ArrayList<>();

        // No path exists
        if (dist[src] == Long.MAX_VALUE) {
            path.add(-1);
            return path;
        }

        // Greedy lexicographically smallest path
        int curr = src;
        path.add(curr);

        while (curr != dest) {

            int next = Integer.MAX_VALUE;

            for (ArrayList<Integer> edge : adj.get(curr - 1)) {

                int v = edge.get(0);
                int w = edge.get(1);

                // Check whether this neighbour belongs
                // to a shortest path to destination
                if (dist[curr] == dist[v] + w) {

                    next = Math.min(next, v);
                }
            }

            curr = next;
            path.add(curr);
        }

        return path;
    }
}