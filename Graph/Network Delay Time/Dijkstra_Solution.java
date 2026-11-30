// 743. Network Delay Time
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a->a[0]));
        ArrayList<ArrayList<int[]>> graph = new ArrayList<>();

        int[] distance =new int[n+1];
        int maxdistance = -1;

        Arrays.fill(distance,Integer.MAX_VALUE);

        pq.offer(new int[]{0,k});
        distance[k] =0;

        for(int i=0;i<=n;i++){
            graph.add(new ArrayList<>());
        }

        for(int[] time : times){
            graph.get(time[0]).add(new int[]{time[1],time[2]});
        }

        while(!pq.isEmpty()){

            int[] node = pq.poll();
            int wt = node[0];

            if(wt>distance[node[1]]){
                continue;
            }

            for(int[] edge : graph.get(node[1])){

                int nei = edge[0];
                int nwt = edge[1];

                if(wt+nwt < distance[nei]){
                    distance[nei] = wt+nwt;
                    pq.offer(new int[]{distance[nei],nei});
                }
            }
        }

        for(int i=1;i<=n;i++){
           maxdistance = Math.max(maxdistance,distance[i]);
        }

        return maxdistance == Integer.MAX_VALUE?-1:maxdistance;
    }
}
