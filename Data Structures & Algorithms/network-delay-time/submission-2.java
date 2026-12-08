class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        
        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        List<List<int[]>> adj = new ArrayList();

        for(int i=0; i<=n; i++){

            adj.add(new ArrayList<int[]>());
        } 

        for(int[] time: times){
            int u = time[0];
            int v = time[1];
            int w = time[2];
            adj.get(u).add(new int[]{v, w});
        }
        
        Queue<int[]> pq= new LinkedList();

        pq.add(new int[]{k, 0});

        dist[0] = 0;
        dist[k] = 0;

        while(!pq.isEmpty()){
            
            int[] node = pq.poll();
            int u = node[0];
            int w = node[1];

            for(int[] nei : adj.get(u)){
                int total = w + nei[1];
                int ne = nei[0];
                if(total<dist[ne]){
                    dist[ne] = total;
                    pq.add(new int[]{ne, total});
                }
            }
        }
            int minCost = Integer.MIN_VALUE;
            for(int i=0; i<=n; i++){
                System.out.println(i + " " + dist[i]);
                if(dist[i] == Integer.MAX_VALUE){
                    return -1;
                }
                minCost = Math.max(dist[i], minCost);
            }

            return minCost;
        }
}
