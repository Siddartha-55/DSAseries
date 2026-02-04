class Solution {
    public int minimumEffortPath(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;
        int[][] vis = new int[n][m];
        for(int i=0;i<n;i++) Arrays.fill(vis[i], 0);
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.add(new int[]{0, 0, 0});
        while(!pq.isEmpty()){
            int[] cur = pq.poll();
            int effort = cur[0];
            int i = cur[1];
            int j = cur[2];
            vis[i][j] = 1;
            if(i == n-1 && j == m-1){
                return effort;
            }   

            if(i > 0 && vis[i-1][j] == 0){
                int newEffort = Math.abs(heights[i][j] - heights[i-1][j]);
                if(newEffort < effort){
                    pq.add(new int[]{effort, i-1, j});
                } else {
                    pq.add(new int[]{newEffort, i-1, j});
                }
            }
            if(j > 0 && vis[i][j-1] == 0){
                int newEffort = Math.abs(heights[i][j] - heights[i][j-1]);
                if(newEffort < effort){
                    pq.add(new int[]{effort, i, j-1});
                } else {
                    pq.add(new int[]{newEffort, i, j-1});
                }
            }
            if(i < n-1 && vis[i+1][j] == 0){
                int newEffort = Math.abs(heights[i][j] - heights[i+1][j]);
                if(newEffort < effort){
                    pq.add(new int[]{effort, i+1, j});
                } else {
                    pq.add(new int[]{newEffort, i+1, j});
                }
            }
            if(j < m-1 && vis[i][j+1] == 0){
                int newEffort = Math.abs(heights[i][j] - heights[i][j+1]);
                if(newEffort < effort){
                    pq.add(new int[]{effort, i, j+1});
                } else {
                    pq.add(new int[]{newEffort, i, j+1});
                }
            }
        }
        return 0;
    }
}