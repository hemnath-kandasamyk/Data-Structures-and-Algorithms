// Shortest Distance in Binary Maze
class Solution {
    public int shortestPath(int[][] mat, int[] src, int[] dest) {
        
        if(mat[src[0]][src[1]] == 0 || mat[dest[0]][dest[1]] == 0){
            return -1;
        }
        
        if(src[0] == dest[0] && src[1] == dest[1]){
            return 0;
        }
        
        int level = 1;
        int n = mat.length;
        int m = mat[0].length;
        
        Queue<int[]> queue = new ArrayDeque<>();
        int[][] path = {{-1,0},{1,0},{0,1},{0,-1}};
        
        queue.offer(new int[]{src[0],src[1]});
        mat[src[0]][src[1]] = 0;
        
        while(!queue.isEmpty()){
            
            int size = queue.size();
            
            for(int i=0;i<size;i++){
                
                int[] curr = queue.poll();
                int row = curr[0];
                int col = curr[1];
                
                for(int j=0;j<4;j++){
                    int nr =row + path[j][0];
                    int nc =col + path[j][1];
                    
                    if(nr>=0 && nc>=0 && nr<n && nc<m && mat[nr][nc] == 1){
                        mat[nr][nc] = 0;
                        
                        if(nr==dest[0] && nc == dest[1]){
                            return level;
                        }
                        
                        queue.offer(new int[]{nr,nc});
                    } 
                }
                
            }
            level++;
        }
        return -1;
    }
}
