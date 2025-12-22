class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> allSols = new ArrayList<>();
        char[][] board = new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(board[i], '.');
        }

        nQueens(board, 0, n, allSols);
        return allSols;
    }
    public void nQueens(char[][] board, int row, int n, List<List<String>> allSols){
        if(row == n){
            List<String> l = new ArrayList<>();
            for(int i=0;i<n;i++){
                l.add(new String(board[i]));
            }
            allSols.add(l);
            return;
        }

        for(int i=0;i<n;i++){
            if(isSafe(board, row, i, n)){
                board[row][i] = 'Q';
                nQueens(board, row + 1, n, allSols);
                board[row][i] = '.';
            }
        }
    }
    public boolean isSafe(char[][] board, int row, int col, int n){

        for(int i=0;i<n;i++){
            if(board[row][i] == 'Q'){
                return false;
            }
        }

        for(int i=0;i<n;i++){
            if(board[i][col] == 'Q'){
                return false;
            }
        }

        for(int i=row, j=col; i>=0 && j>=0; i--, j--){
            if(board[i][j] == 'Q'){
                return false;
            }
        }

        for(int i=row, j=col; i>=0 && j<n; i--, j++){
            if(board[i][j] == 'Q'){
                return false;
            }
        }

        return true;
    }
}