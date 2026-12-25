class Solution {
    public boolean validTree(int n, int[][] edges) {
        if(edges.length != n-1 ){
            return false;
        }

        List<List<Integer>> adj = new ArrayList<>();
        Queue<Integer> que = new LinkedList<>();
        int count = 0;


        for (int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for (int [] edge : edges){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        que.add(0);
        int [] vis = new int [n];
        vis[0] = 1;
        count++;
        while (!que.isEmpty()){
            int out = que.poll();

            for (int ad : adj.get(out)){
                if (vis[ad] != 1){
                    que.add(ad);
                    vis[ad] = 1;
                    count++;
                }

            }
        }
        
        return count == n;



    }
}
