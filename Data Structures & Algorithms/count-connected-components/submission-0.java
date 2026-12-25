class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        Queue <Integer> queue = new LinkedList<>();
        int count = 0;
        int[] vis = new int[n];

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        for (int i = 0; i < n; i++) {
            if (vis[i] != 1) {
                bfs(queue, vis, i, adj);
                count++;
            }
        }
        return count;
    }
    public void bfs(Queue<Integer> queue, int[] vis, int i, List<List<Integer>> adj) {
        vis[i] = 1;
        queue.add(i);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            for (int neigh : adj.get(node)) {
                if (vis[neigh] != 1) {
                    queue.add(neigh);
                    vis[neigh] = 1;
                }
            }
        }
    }
}
