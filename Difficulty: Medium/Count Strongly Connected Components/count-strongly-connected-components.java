import java.util.*;

class Solution {
    private int timer;
    private int sccCount;

    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        int[] disc = new int[V];
        int[] low = new int[V];
        boolean[] onStack = new boolean[V];
        Arrays.fill(disc, -1);

        Deque<Integer> stack = new ArrayDeque<>();
        timer = 0;
        sccCount = 0;

        for (int i = 0; i < V; i++) {
            if (disc[i] == -1) {
                dfs(i, adj, disc, low, onStack, stack);
            }
        }

        return sccCount;
    }

    private void dfs(int u, ArrayList<ArrayList<Integer>> adj, int[] disc, int[] low,
                     boolean[] onStack, Deque<Integer> stack) {
        disc[u] = low[u] = timer++;
        stack.push(u);
        onStack[u] = true;

        for (int v : adj.get(u)) {
            if (disc[v] == -1) {
                dfs(v, adj, disc, low, onStack, stack);
                low[u] = Math.min(low[u], low[v]);
            } else if (onStack[v]) {
                low[u] = Math.min(low[u], disc[v]);
            }
        }

        // u is the root of an SCC
        if (low[u] == disc[u]) {
            sccCount++;
            while (true) {
                int node = stack.pop();
                onStack[node] = false;
                if (node == u) break;
            }
        }
    }
}