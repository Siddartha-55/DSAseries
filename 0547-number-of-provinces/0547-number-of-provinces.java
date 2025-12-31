class Solution {
    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int[] visited = new int[isConnected.length + 1];
        int count = 0;
        for(int i=0;i<=isConnected.length;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<isConnected.length;i++){
            for(int j=0;j<isConnected.length;j++){
                if(isConnected[i][j] == 1 && i != j){
                    adj.get(i+1).add(j+1);
                }
            }
        }

        for(int i=1;i<visited.length;i++){
            if(visited[i] != 1){
                count++;
                dfs(adj, visited, i);
            }
        }
        return count;
    }
    public void dfs(ArrayList<ArrayList<Integer>> adj, int[] visited, int node){
        visited[node] = 1;
        System.out.println(node);
        for(int neighbour: adj.get(node)){
            if(visited[neighbour] != 1){
                dfs(adj, visited, neighbour);
            }
        }
    }
}