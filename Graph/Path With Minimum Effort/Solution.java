// 1631. Path With Minimum Effort
class Solution {
    public int minimumEffortPath(int[][] heights) {
        
        int n = heights.length;
        int m = heights[0].length;

        int[][] distance = new int[n][m];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[0],b[0]));

        int[][] path = {{-1,0},{1,0},{0,-1},{0,1}};

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                distance[i][j] = Integer.MAX_VALUE;
            }
        }

        distance[0][0] = 0;
        pq.offer(new int[]{0,0,0});

        while(!pq.isEmpty()){

            int[] curr = pq.poll();

            int row = curr[1];
            int col = curr[2];
            int wt = curr[0];

            if(row == n-1 && col == m-1){
                return wt;
            }

            if(wt > distance[row][col]){
                continue;
            }

            for(int i=0;i<4;i++){
                
                int nr = row + path[i][0];
                int nc = col + path[i][1];

                if(nr>=0 && nc>=0 && nr<n && nc<m){

                    int edgeDiff = Math.abs(heights[row][col] - heights[nr][nc]);
                    int newEffort = Math.max(wt, edgeDiff);

                    if(newEffort < distance[nr][nc]){
                        distance[nr][nc] = newEffort;
                        pq.offer(new int[]{newEffort, nr, nc});
                    }
                }
            }
        }
        return distance[n-1][m-1];
    }
}
