class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] visited = new int[m][n];
        int count = 0;

        System.out.println(grid[0][0] == '1');

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j] == '1' && visited[i][j] != 1){
                    count++;
                    dfs(grid, visited, i, j);
                }
            }
        }
        
        return count;
    }
    public void dfs(char[][] grid, int[][] visited, int i, int j){
        int m = grid.length;
        int n = grid[0].length;

        visited[i][j] = 1;
        if(i > 0 && grid[i-1][j] == '1' && visited[i-1][j] != 1){
            dfs(grid, visited, i-1, j);
        }
        if(i < m-1 && grid[i+1][j] == '1' && visited[i+1][j] != 1){
            dfs(grid, visited, i+1, j);
        }
        if(j > 0 && grid[i][j-1] == '1' && visited[i][j-1] != 1){
            dfs(grid, visited, i, j-1);
        }
        if(j < n-1 && grid[i][j+1] == '1' && visited[i][j+1] != 1){
            dfs(grid, visited, i, j+1);
        }
    }
}