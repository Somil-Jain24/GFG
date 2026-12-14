class Solution {

    void dfs1(int u, ArrayList<ArrayList<Integer>> adj,
              boolean[] vis, Stack<Integer> st) {

        vis[u] = true;

        for (int v : adj.get(u)) {
            if (!vis[v]) {
                dfs1(v, adj, vis, st);
            }
        }

        st.push(u);
    }

    void dfs2(int u, ArrayList<ArrayList<Integer>> rev,
              boolean[] vis, int[] comp, int id, int[] count) {

        vis[u] = true;
        comp[u] = id;
        count[0]++;

        for (int v : rev.get(u)) {
            if (!vis[v]) {
                dfs2(v, rev, vis, comp, id, count);
            }
        }
    }

    int reachableRooms(int n, int[][] gates) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
            rev.add(new ArrayList<>());
        }

        // Build original and reverse graphs
        for (int[] edge : gates) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            rev.get(v).add(u);
        }

        boolean[] vis = new boolean[n + 1];
        Stack<Integer> st = new Stack<>();

        // First DFS
        for (int i = 1; i <= n; i++) {
            if (!vis[i]) {
                dfs1(i, adj, vis, st);
            }
        }

        // Second DFS: Find SCCs
        java.util.Arrays.fill(vis, false);

        int[] comp = new int[n + 1];
        int[] sizes = new int[n + 1];

        int id = 0;

        while (!st.isEmpty()) {
            int u = st.pop();

            if (!vis[u]) {
                int[] count = {0};

                dfs2(u, rev, vis, comp, id, count);

                sizes[id] = count[0];
                id++;
            }
        }

        // Find SCCs with outgoing edges
        boolean[] hasOut = new boolean[id];

        for (int[] edge : gates) {
            int u = edge[0];
            int v = edge[1];

            if (comp[u] != comp[v]) {
                hasOut[comp[u]] = true;
            }
        }

        // Count sink SCCs
        int ans = 0;
        int sinkCount = 0;

        for (int i = 0; i < id; i++) {
            if (!hasOut[i]) {
                sinkCount++;
                ans = sizes[i];
            }
        }

        return sinkCount == 1 ? ans : 0;
    }
}