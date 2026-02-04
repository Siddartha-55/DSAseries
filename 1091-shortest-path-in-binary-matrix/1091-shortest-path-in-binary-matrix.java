class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        if(grid[0].length == 1 && grid[0][0] == 0) return 1;
        if(grid[0][0] != 0) return -1;
        int n = grid.length;
        int[][] vis = new int[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(vis[i], 0);
        }
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0, 0});
        vis[0][0] = 1;
        int path = 1;
        while(!q.isEmpty()){
            int len = q.size();
            for(int k=0;k<len;k++){
                int[] cur = q.poll();
                int i = cur[0];
                int j = cur[1];
                if(i > 0 && j > 0 && vis[i-1][j-1] != 1 && grid[i-1][j-1] == 0){
                    q.offer(new int[]{i-1, j-1});
                    vis[i-1][j-1] = 1;
                }
                if(i > 0 && vis[i-1][j] != 1 && grid[i-1][j] == 0){
                    q.offer(new int[]{i-1, j});
                    vis[i-1][j] = 1;
                }
                if(i > 0 && j < n-1 && vis[i-1][j+1] != 1 && grid[i-1][j+1] == 0){
                    q.offer(new int[]{i-1, j+1});
                    vis[i-1][j+1] = 1;
                }
                if(j > 0 && vis[i][j-1] != 1 && grid[i][j-1] == 0){
                    q.offer(new int[]{i, j-1});
                    vis[i][j-1] = 1;
                }
                if(j < n-1 && vis[i][j+1] != 1 && grid[i][j+1] == 0){
                    if(i == n-1 && j+1 == n-1){
                        return path+1;
                    }
                    q.offer(new int[]{i, j+1});
                    vis[i][j+1] = 1;
                }
                if(i < n-1 && j > 0 && vis[i+1][j-1] != 1 && grid[i+1][j-1] == 0){
                    if(i+1 == n-1 && j-1 == n-1){
                        return path+1;
                    }
                    q.offer(new int[]{i+1, j-1});
                    vis[i+1][j-1] = 1;
                }
                if(i < n-1 && vis[i+1][j] != 1 && grid[i+1][j] == 0){
                    if(i+1 == n-1 && j == n-1){
                        return path+1;
                    }
                    q.offer(new int[]{i+1, j});
                    vis[i+1][j] = 1;
                }
                if(i < n-1 && j < n-1 && vis[i+1][j+1] != 1 && grid[i+1][j+1] == 0){
                    if(i+1 == n-1 && j+1 == n-1){
                        return path+1;
                    }
                    q.offer(new int[]{i+1, j+1});
                    vis[i+1][j+1] = 1;
                }
            }
            path++;

        }
        return -1;
    }
}