// 2360. Longest Cycle in a Graph
class Solution {
    public int longestCycle(int[] edges) {
        
        int n = edges.length;
        int[] indegree = new int[n];
        Queue<Integer> queue = new ArrayDeque<>();
        int maxcycle = -1;

        for(int i=0;i<n;i++){
            if(edges[i] != -1){
                indegree[edges[i]]++;
            }
        }

        for(int i=0;i<n;i++){

            if(indegree[i] == 0){
                queue.offer(i);
            }
        }

        while(!queue.isEmpty()){
            
            int node = queue.poll();
            int next = edges[node];

            if(next == -1){
                continue;
            }

            indegree[next]--;
            if(indegree[next] == 0){
                queue.offer(next);
            }
        }

        for(int i=0;i<n;i++){

            if(indegree[i]>0){

                int length = 0;
                int node = i;

                while(indegree[node] != 0){
                    indegree[node]--;
                    node = edges[node];
                    length++;
                }
                maxcycle = Math.max(maxcycle,length);
            }
        }

        return maxcycle;
    }
}
