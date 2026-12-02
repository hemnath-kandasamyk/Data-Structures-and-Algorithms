// 2374. Node With Highest Edge Score
class Solution {
    public int edgeScore(int[] edges) {
        
        int n = edges.length;
        long[] degree = new long[n];
        int node = 0;

        for(int i=0;i<n;i++){
            degree[edges[i]]+=i;
        }

        for(int i=0;i<n;i++){
            if(degree[i]>degree[node]){
                node = i;
            }
        }
        return node;
    }
}
