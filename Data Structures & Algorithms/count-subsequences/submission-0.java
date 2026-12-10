class Solution {
    public int numDistinct(String s, String t) {
        int[][] dp = new int[s.length()][t.length()];
        for(int[] arr : dp){
            Arrays.fill(arr,-1);
        }
        return solve(0,0,s,t,dp);        
    }

    private int solve(int sidx, int tidx, String s, String t, int[][] dp){
        if(sidx==s.length()){
            return tidx == t.length() ? 1 : 0;
        }

        if(tidx == t.length()){
            return 1;
        }

        if(dp[sidx][tidx]!=-1){
            return dp[sidx][tidx];
        }
        int take = 0, notTake = 0;

        if(s.charAt(sidx)==t.charAt(tidx)){
            take = solve(sidx+1,tidx+1,s,t,dp);
        }

        notTake = solve(sidx+1,tidx,s,t,dp);

        return dp[sidx][tidx] = take + notTake;
    }
}
