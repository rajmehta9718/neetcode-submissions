class Solution {
    public int lengthOfLIS(int[] nums) {
        int[][] dp = new int[nums.length][nums.length+1];
        for(int[] arr : dp) Arrays.fill(arr,-1);
        return solve(0, -1, nums, dp);
    }

    private int solve(int idx, int prevIdx, int[] nums, int[][] dp){
        if(idx==nums.length){
            return 0;
        }

        int take = 0;
        int notTake = 0;

        if(dp[idx][prevIdx+1]!=-1){
            return dp[idx][prevIdx+1];
        }
        if(prevIdx==-1 || nums[idx]>nums[prevIdx]){
            take = 1 + solve(idx+1,idx,nums,dp);
        }
        
        notTake = 0 + solve(idx+1,prevIdx,nums,dp);

        return dp[idx][prevIdx+1] = Math.max(take,notTake);
    }
}
