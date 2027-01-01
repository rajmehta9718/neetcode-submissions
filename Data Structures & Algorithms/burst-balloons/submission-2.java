class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] newnum = new int[n+2];

        for(int i = 0; i < nums.length; i++){
            newnum[i+1] = nums[i];
        }
        newnum[0]=1;
        newnum[n+1]=1;
        int[][] dp = new int[n+2][n+2];

        for(int l = n+1; l >= 0; l--){
            for(int r = 0; r<n+2; r++){
            int best = 0;
                for(int k = l+1; k<r; k++){
            best = Math.max(best, dp[l][k] + dp[k][r] + newnum[l] * newnum[k] * newnum[r]);
                }
                dp[l][r] = best;
            }
        }

        return dp[0][n+1];
    }
}