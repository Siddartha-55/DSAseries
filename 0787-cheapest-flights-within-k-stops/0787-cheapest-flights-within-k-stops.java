class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        int[] dist = new int[n];
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
            dist[i] = Integer.MAX_VALUE;
        }
        for(int[] edge: flights){
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];
            adj.get(u).add(new int[]{v, w});
        }
        Queue<int[]> pq = new LinkedList<>();
        pq.offer(new int[]{0, src, 0});
        while(!pq.isEmpty()){
            int[] cur = pq.poll();
            int stops = cur[0];
            int node = cur[1];
            int weight = cur[2];
            // System.out.println(stops+ " " + node + " " + weight);
            
            if(stops > k) continue;

            for(int[] lis: adj.get(node)){
                int ne = lis[0];
                int w = lis[1];
                if(w + weight < dist[ne] && stops <= k){
                    dist[ne] = weight + w;
                    pq.add(new int[]{stops+1, ne, w + weight});
                }
            }
        }
        if(dist[dst] == Integer.MAX_VALUE) return -1;
        return dist[dst];
    }
}