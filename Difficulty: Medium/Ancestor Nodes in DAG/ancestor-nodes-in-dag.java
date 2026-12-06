class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++)
            ans.add(new ArrayList<>());

        for (int i = 0; i < n; i++) {
            boolean[] vis = new boolean[n];
            dfs(i, adj, vis);

            for (int j = 0; j < n; j++) {
                if (vis[j] && j != i)
                    ans.get(j).add(i);
            }
        }
        return ans;
    }

    void dfs(int u, ArrayList<ArrayList<Integer>> adj,
             boolean[] vis) {
        vis[u] = true;
        for (int v : adj.get(u))
            if (!vis[v]) dfs(v, adj, vis);
    }
}