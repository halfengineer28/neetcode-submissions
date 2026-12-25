class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int islands = 0;

        int [][] vis = new int [n][m];

        for (int i = 0; i < n; i++){
            for (int j = 0; j < m; j++){
                if(grid[i][j] == '1' && vis[i][j] != 1){
                    islands++;
                    dfs(grid, vis, i, j);
                }

            }
        }


        return islands;
        
    }
    public void dfs (char[][] grid, int[][] vis, int r, int c){
            int n = grid.length;
            int m = grid[0].length;

            int [] rows = new int []{-1, 0, 1, 0};
            int [] cols = new int []{0, 1, 0, -1};

            for (int i = 0; i < 4; i++){
                int nrow = r + rows[i];
                int ncols = c + cols[i];
                if(nrow >= 0 && nrow < n && ncols >= 0 && ncols < m && vis[nrow][ncols] != 1 && grid[nrow][ncols] == '1'){
                    vis[nrow][ncols] = 1;
                    dfs(grid, vis, nrow, ncols);
                }
            }
         
    }
}
