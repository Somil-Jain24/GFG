class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size(), sum = 0;
        boolean[] vis = new boolean[n];

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.add(new int[]{0, 0});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int wt = cur[0], u = cur[1];

            if (vis[u]) continue;

            vis[u] = true;
            sum += wt;

            for (ArrayList<Integer> e : adj.get(u)) {
                int v = e.get(0), w = e.get(1);
                if (!vis[v])
                    pq.add(new int[]{w, v});
            }
        }
        return sum;
    }
}