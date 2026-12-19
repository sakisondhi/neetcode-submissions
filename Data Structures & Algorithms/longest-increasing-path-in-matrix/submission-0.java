class Solution {
    private int dfs(int[][] matrix, int[][] dp, int x, int y, int prevVal){
        int m = matrix.length;
        int n = matrix[0].length;

        if(x==m || y ==n || x==-1 || y==-1) return 0;

        if(prevVal >= matrix[x][y]) return 0;

        if(dp[x][y]>0) return dp[x][y];

        int[][] diff = {
            {0,1},
            {0,-1},
            {1,0},
            {-1,0}
        };

        int max = 0;
        for(int i=0; i<4; i++){
            max = Math.max(dfs(matrix, dp, x+diff[i][0], y+diff[i][1], matrix[x][y]), max);
        }

        return dp[x][y] = 1+max;
    }

    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] dp = new int[m][n];

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                dfs(matrix, dp, i, j,-1);
            }
        }
        int maxCount=0;

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                maxCount = Math.max(maxCount, dp[i][j]);
            }
        }

        return maxCount;
    }
}
