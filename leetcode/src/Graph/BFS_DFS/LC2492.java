package Graph.BFS_DFS;

import java.util.ArrayList;

public class LC2492 {
    int min;

    public void dfs(int source, ArrayList<ArrayList<int[]>> adj, boolean[] visited) {
        visited[source] = true;
        for (int[] n : adj.get(source)) {
            int node = n[0];
            int wt = n[1];
            min = Math.min(min, wt);

            if (!visited[node]) {
                dfs(node, adj, visited);
            }
        }
    }

    public void addEdge(int u, int v, int wt, ArrayList<ArrayList<int[]>> adj) {
        adj.get(u).add(new int[]{v, wt});
        adj.get(v).add(new int[]{u, wt});
    }

    public int minScore(int n, int[][] roads) {
        min = Integer.MAX_VALUE;
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] road : roads) {
            addEdge(road[0], road[1], road[2], adj);
        }

        boolean[] visited = new boolean[n + 1];
        dfs(1, adj, visited);
        return min;
    }
    public static void main(String[] args) {
        LC2492 ob = new LC2492();
        int n = 4;
        int[][] roads = new int[][]{{1, 2, 2}, {1, 3, 4}, {3, 4, 7}};
        System.out.println(ob.minScore(n , roads));
    }
}
