// 2328. Number of Increasing Paths in a Grid
// Dynamic Programming + Depth-First Search + Memoization
class Solution {

    int n,m;

    long[][] dp;
    int mod = 1_000_000_007;

    int[][] path = {{-1,0},{1,0},{0,-1},{0,1}};

    public int countPaths(int[][] grid) {
        
        this.n = grid.length;
        this.m = grid[0].length;

        this.dp = new long[n][m];
        long count = 0;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                count = (count + dfs(grid,i,j)) %mod;
            }
        }

        return (int)count;
    }

    private long dfs(int[][] grid,int row,int col){

        if(dp[row][col] != 0){
            return dp[row][col];
        }

        long ways = 1;

        for(int i=0;i<4;i++){
            int nr = row + path[i][0];
            int nc = col + path[i][1];

            if(nr>=0 && nc>=0 && nr<n && nc<m && grid[nr][nc]>grid[row][col]){
                ways = (ways+dfs(grid,nr,nc)) % mod;
            }
        }

        dp[row][col] = ways;
        return ways;
    }
}
