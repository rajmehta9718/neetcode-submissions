class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] dp = new int[text1.length()][text2.length()];
        for(int[] arr : dp)Arrays.fill(arr,-1);
        return solve(0,0,text1,text2,dp);        
    }

    private int solve(int idx1, int idx2, String text1, String text2, int[][] dp){

        if(idx1==text1.length() || idx2==text2.length()){
            return 0;
        }

        if(dp[idx1][idx2]!=-1){
            return dp[idx1][idx2];
        }
        int take1 = 0, take2 = 0, take3 = 0;

        if(text1.charAt(idx1)==text2.charAt(idx2)){
            take1 = 1 + solve(idx1+1,idx2+1,text1,text2,dp);
        } else{
            take2 = 0 + solve(idx1+1,idx2,text1,text2,dp);
            take3 = 0 + solve(idx1,idx2+1,text1,text2,dp);
        }

        return dp[idx1][idx2] = Math.max(take1, Math.max(take2,take3));
    }
}
