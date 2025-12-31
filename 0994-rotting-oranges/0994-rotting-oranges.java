class Solution {
    public int time = 0;
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] visited = new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(visited[i], 0);
        }
        Queue<int[]> q = new LinkedList<>();
        int count = 0;
        int flag = 0;

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j] == 2){
                    q.offer(new int[]{i, j});
                    visited[i][j] = 1;
                    flag = 1;
                }
                if(grid[i][j] == 1){
                    flag = 1;
                }
            }
        }
        if(flag == 0) return 0;

        while(!q.isEmpty()){
            count++;
            int len = q.size();
            for(int k=0;k<len;k++){
                int[] cur = q.poll();
                int i = cur[0], j = cur[1];
                System.out.println(count+ " " + i + " " + j);
                grid[i][j] = 2;
                if(i > 0 && grid[i-1][j] == 1 && visited[i-1][j] != 1){
                    visited[i-1][j] = 1;
                    q.offer(new int[]{i-1, j});
                }
                if(i < m-1 && grid[i+1][j] == 1 && visited[i+1][j] != 1){
                    visited[i+1][j] = 1;
                    q.offer(new int[]{i+1, j});    
                }
                if(j > 0 && grid[i][j-1] == 1 && visited[i][j-1] != 1){
                    visited[i][j-1] = 1;
                    q.offer(new int[]{i, j-1});    
                }
                if(j < n-1 && grid[i][j+1] == 1 && visited[i][j+1] != 1){
                    visited[i][j+1] = 1;
                    q.offer(new int[]{i, j+1});    
                }
            }
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j] == 1){
                    return -1;
                }
            }
        }
        return count-1;
    }
}