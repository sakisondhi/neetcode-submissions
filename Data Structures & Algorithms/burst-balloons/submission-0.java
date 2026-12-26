class Solution {
    public int calc(int[] nums, int start, int end, int[][] dp){
        // if(start==end){
        //     return nums[start];
        // }
        // if(dp[start][end]!=0) return dp[start][end];
        // int max = 1;
        // for(int i=start; i<=end; i++){
        //     int mul = 1;
        //     if(i==start){
        //         mul = 1*nums[i]*calc(nums, i+1, end, dp);
        //     }else if(i==end){
        //         mul = calc(nums, start, i-1, dp)*nums[i]*1;
        //     }else{
        //         mul = calc(nums, start, i-1, dp)*nums[i]*calc(nums, i+1, end, dp);
        //     }
        //     max = Math.max(max, mul);
        // }
        // return dp[start][end] = max;
        if (start > end) {
            return 0;
        }

        if (dp[start][end] != -1) {
            return dp[start][end];
        }

        int max = 0;

        for (int i = start; i <= end; i++) {
            int coins = nums[start - 1] * nums[i] * nums[end + 1]
                      + calc(nums, start, i - 1, dp)
                      + calc(nums, i + 1, end, dp);

            max = Math.max(max, coins);
        }

        return dp[start][end] = max;
    } 
    public int maxCoins(int[] nums) {
        // int n = nums.length;
        // int[] visited = new int[n];
        // int[][] dp = new int[n][n];

        // return calc(nums, 0, n-1, dp);

        int n = nums.length;

        int[] balloons = new int[n + 2];
        balloons[0] = balloons[n + 1] = 1;

        System.arraycopy(nums, 0, balloons, 1, n);

        int[][] dp = new int[n + 2][n + 2];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return calc(balloons, 1, n, dp);
    }
}
