class Solution {
    public boolean validTree(int n, int[][] edges) {
        if (edges.length !=  n-1){
            return false;
        }

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for (int [] edge : edges){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        Queue<Integer> que = new LinkedList<>();
        int count = 0;
        int [] vis = new int [n];
        que.add(0);
        vis[0] = 1;
        count++;

        while (!que.isEmpty()){
            int node = que.poll();
            for (int neigh : adj.get(node)){
                if (vis[neigh] != 1){
                    que.add(neigh);
                    vis[neigh] = 1;
                    count++;

                }
            }
        }
        return count == n;
    }
}
