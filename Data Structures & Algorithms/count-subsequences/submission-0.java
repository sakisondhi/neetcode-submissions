class Solution {
    private int traverse(String s, int sI, String t, int tI, int[][] dp){
        if(tI == t.length()) return 1;
        if(sI == s.length()) return 0;
        if(dp[sI][tI]>=0) return dp[sI][tI];
        if(s.charAt(sI) == t.charAt(tI)){
            return dp[sI][tI] = traverse(s, sI+1, t, tI+1, dp) 
                        + traverse(s, sI+1, t, tI, dp);
        }
        return dp[sI][tI] = traverse(s, sI+1, t, tI, dp);
    }
    public int numDistinct(String s, String t) {
        int[][] dp = new int[s.length()][t.length()];
        for(int i=0; i<s.length(); i++){
            for(int j=0; j<t.length(); j++)
                dp[i][j]=-1;
        }

        return traverse(s, 0, t, 0, dp);
    }
}
