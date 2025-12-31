class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc] == color){
            return image;
        }

        
        dfs(image, sr, sc, color);
        return image;
    }
    public void dfs(int[][] image, int i, int j, int newColor){
        int m = image.length;
        int n = image[0].length;
        int color = image[i][j];
        image[i][j] = newColor;
        if(i > 0 && image[i-1][j] == color){
            dfs(image, i-1, j, newColor);
        }
        if(i < m-1 && image[i+1][j] == color){
            dfs(image, i+1, j, newColor);
        }
        if(j > 0 && image[i][j-1] == color){
            dfs(image, i, j-1, newColor);
        }
        if(j < n-1 && image[i][j+1] == color){
            dfs(image, i, j+1, newColor);
        }
    }
}