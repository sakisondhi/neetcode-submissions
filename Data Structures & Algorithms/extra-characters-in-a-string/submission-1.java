class Solution {
    int[][] dp;

    public int dfs(String s, String[] dictionary, int currentStart, int remainingUntilNow){
        if (currentStart == s.length()) {
            return remainingUntilNow;
        }
        if(dp[currentStart][remainingUntilNow]>-1) return dp[currentStart][remainingUntilNow];

        int x = s.length();
        for(String sD : dictionary){
            if(currentStart+sD.length() <= s.length() &&
            s.substring(currentStart, currentStart+sD.length()).equals(sD)){
                    // minRemaining = Math.min(minRemaining, remainingUntilNow - sD.length());
                    x = Math.min(dfs(s, dictionary, currentStart+sD.length(), remainingUntilNow - sD.length()), x);
            }
        }

        int y = dfs(s, dictionary, currentStart+1, remainingUntilNow);

        return dp[currentStart][remainingUntilNow] = Math.min(x, y);
    }

    public int minExtraChar(String s, String[] dictionary) {
        // Set<String> dict = new HashSet<>();

        // for(String sd: dictionary){
        //     dict.add(sd);
        // }
        // int[] minRemaining = {s.length()};
        dp = new int[s.length()][s.length()+1];
        for(int i=0; i<s.length(); i++) {
            for(int j=0; j<s.length()+1; j++)
                dp[i][j]=-1;
        }
        
        return dfs(s, dictionary, 0, s.length());

        // return minRemaining[0];
    }
}