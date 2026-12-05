class Solution {
    void dfs(int u, ArrayList<ArrayList<Integer>> adj,
             boolean[] vis, Stack<Integer> st) {
        vis[u] = true;

        for (int v : adj.get(u))
            if (!vis[v])
                dfs(v, adj, vis, st);

        st.push(u);
    }

    void dfs2(int u, ArrayList<ArrayList<Integer>> rev,
              boolean[] vis) {
        vis[u] = true;

        for (int v : rev.get(u))
            if (!vis[v])
                dfs2(v, rev, vis);
    }

    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();

        boolean[] vis = new boolean[n];
        Stack<Integer> st = new Stack<>();

        // Step 1: DFS and store finishing order
        for (int i = 0; i < n; i++)
            if (!vis[i])
                dfs(i, adj, vis, st);

        // Step 2: Create transpose graph
        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();

        for (int i = 0; i < n; i++)
            rev.add(new ArrayList<>());

        for (int u = 0; u < n; u++)
            for (int v : adj.get(u))
                rev.get(v).add(u);

        // Step 3: DFS on transpose graph
        vis = new boolean[n];
        int count = 0;

        while (!st.isEmpty()) {
            int u = st.pop();

            if (!vis[u]) {
                dfs2(u, rev, vis);
                count++;
            }
        }

        return count;
    }
}