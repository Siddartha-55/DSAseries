class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] visited = new int[m][n];
        int[][] dist = new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(visited[i], 0);
        }
        Queue<Pair> q = new LinkedList<>();
        for(int i =0;i<m;i++){
            for(int j=0;j<n;j++){
                if(mat[i][j] == 0){
                    visited[i][j] = 1;
                    q.offer(new Pair(i, j, 0));
                }
            }
        }
        while(!q.isEmpty()){
            Pair cur = q.poll();
            int i = cur.row, j = cur.col, d = cur.dist;
            dist[i][j] = d;
            if(i > 0 && visited[i-1][j] != 1){
                visited[i-1][j] = 1;
                q.offer(new Pair(i-1, j, d+1));
            }
            if(i < m-1 && visited[i+1][j] != 1){
                visited[i+1][j] = 1;
                q.offer(new Pair(i+1, j, d+1));
            }
            if(j > 0 && visited[i][j-1] != 1){
                visited[i][j-1] = 1;
                q.offer(new Pair(i, j-1, d+1));
            }
            if(j < n-1 && visited[i][j+1] != 1){
                visited[i][j+1] = 1;
                q.offer(new Pair(i, j+1, d+1));
            }
        }
        return dist;
    }
}
class Pair{
    int row;
    int col;
    int dist;
    Pair(int row, int col, int dist){
        this.row = row;
        this.col = col;
        this.dist = dist;
    }
}