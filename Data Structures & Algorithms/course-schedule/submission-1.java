class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int n = numCourses;
        int [] indegree = new int [n];
        Queue<Integer> queue = new LinkedList<>();
        List<List<Integer>> adj = new ArrayList<>();
        int finished = 0;

        for (int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }

        for (int [] pre : prerequisites){
            indegree[pre[1]]++;
            adj.get(pre[0]).add(pre[1]);
        }

        

        for (int i = 0; i < n; i++){
            if (indegree[i] == 0){
                
                queue.add(i);
            }
        }

        while(!queue.isEmpty()){
            int out = queue.poll();
            finished++;
            for (int neigh : adj.get(out)){
                indegree[neigh]--;
                if (indegree[neigh] == 0){
                    queue.add(neigh);
                }
            }

        }
        return finished == numCourses;
        
    }
}
