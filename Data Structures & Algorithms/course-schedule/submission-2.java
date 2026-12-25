class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        int n = numCourses;
        int [] indegree = new int [n];
        List<List<Integer>> adj = new ArrayList<>();
        Queue <Integer> que = new LinkedList<>();
        int finish = 0;

        for (int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for (int [] pre : prerequisites){
            indegree[pre[1]]++;
            adj.get(pre[0]).add(pre[1]);
        }

        for (int i = 0; i < n; i++){
            if (indegree[i] == 0){
                que.add(i);
            }
        }

        while (!que.isEmpty()){
            int node = que.poll();
            finish++;

            for(int neigh : adj.get(node)){
                indegree[neigh]--;
                if (indegree[neigh] == 0){
                    que.add(neigh);
                }
            }

        }

    return finish == n;
        
        
    }
}
