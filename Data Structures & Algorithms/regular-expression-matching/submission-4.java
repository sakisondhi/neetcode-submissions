class Solution {
    public boolean traverse(String s, int i, String p, int j, int[][] dp){
        if(j == p.length()) return i == s.length();

        if(dp[i][j]>0) return (dp[i][j]==1) ? false : true;

        boolean match = i < s.length() &&
                        (s.charAt(i) == p.charAt(j) ||
                         p.charAt(j) == '.');

        if(j+1 < p.length() && p.charAt(j+1) == '*'){
            boolean res = traverse(s, i, p, j+2, dp) ||
                   (match && traverse(s, i+1, p, j, dp));
            if(res) dp[i][j]=2;
            else dp[i][j]=1;
            return res;
        }

        if(match){
            boolean res = traverse(s, i+1, p, j+1, dp);
            if(res) dp[i][j]=2;
            else dp[i][j]=1;
            return res;
        }

        dp[i][j]=1; 

        return false;
    }

    public boolean isMatch(String s, String p) {
        int[][] dp = new int[s.length()+1][p.length()+1];
        return traverse(s, 0, p, 0, dp);
    }
}


//  . -> i++, j++ 
//  X(match) -> i++, j++
//  X(unmatch) -> return false;
//  * -> j++ / i++, j++ / i++