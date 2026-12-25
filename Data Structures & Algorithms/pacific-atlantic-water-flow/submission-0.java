class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        int n = heights.length;
        int m = heights[0].length;

        boolean [][] pacific = new boolean [n][m];
        boolean [][] atlantic = new boolean [n][m];


        for (int i = 0; i < n; i++){
            dfs(heights, pacific, i, 0);
            dfs(heights , atlantic,  i, m-1);
        }

        for (int i = 0; i < m; i++){
            dfs(heights, pacific, 0, i);
            dfs(heights, atlantic,  n-1,i);
        }

        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++){
            for (int j = 0; j < m; j++){
                if (pacific[i][j] && atlantic[i][j]){
                    ans.add(Arrays.asList(i, j));
                }

            }
        }
        return ans;
        
        
    }
    public void dfs(int [][] heights, boolean [][] vis, int r, int c){
        int n = heights.length;
        int m = heights[0].length;
        vis[r][c] = true;

        int [] rows = new int []{-1,0, 1, 0};
        int [] cols = new int []{0,1, 0, -1};

        for (int i = 0; i < 4; i++){
            int nrow = r + rows[i];
            int ncols = c + cols[i];
            if (nrow < n && nrow >= 0 && ncols < m && ncols >= 0 && !vis[nrow][ncols] && heights[r][c] <= heights[nrow][ncols]){
                dfs(heights, vis, nrow, ncols);
            }
        }
    }
}
