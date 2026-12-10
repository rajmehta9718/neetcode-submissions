class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[nums.length];
        Arrays.fill(dp,-1);

        return solve(n-1,nums,dp);
    }

    private int solve(int idx, int[] nums, int[] dp) {
       if(idx==0){
        return nums[0];
       }
       if(idx==1){
        return Math.max(nums[0],nums[1]);
       }
       if(dp[idx]!=-1){
        return dp[idx];
       }
       int rob1 = Integer.MIN_VALUE;
       int rob2 = Integer.MIN_VALUE;
    rob1 = nums[idx]+solve(idx-2,nums,dp);
    rob2 = solve(idx-1,nums,dp);
    
    return dp[idx] = Math.max(rob1,rob2);
    }
}
