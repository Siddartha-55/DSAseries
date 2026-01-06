class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        int[][] visited = new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(visited[0], 0);
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i == 0 || j == 0 || i == m-1 || j == n-1){
                    if(board[i][j] == 'O' && visited[i][j] != 1){
                        dfs(board, visited, i, j);
                    }
                }
            }
        }
        for(int i=1;i<m-1;i++){
            for(int j=1;j<n-1;j++){
                if(board[i][j] == 'O' && visited[i][j] != 1){
                    board[i][j] = 'X';
                }
            }
        }
    }
    public void dfs(char[][] board, int[][] visited, int i, int j){
        int m = board.length;
        int n = board[0].length;
        // System.out.println(i+" "+j);
        visited[i][j] = 1;
        if(i > 0 && visited[i-1][j] != 1 && board[i-1][j] == 'O'){
            dfs(board, visited, i-1, j);
        }
        if(i < m-1 && visited[i+1][j] != 1 && board[i+1][j] == 'O'){
            dfs(board, visited, i+1, j);
        }
        if(j > 0 && visited[i][j-1] != 1 && board[i][j-1] == 'O'){
            dfs(board, visited, i, j-1);
        }
        if(j < n-1 && visited[i][j+1] != 1 && board[i][j+1] == 'O'){
            dfs(board, visited, i, j+1);
        }
    }
}