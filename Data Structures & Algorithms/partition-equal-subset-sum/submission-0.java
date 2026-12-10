class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for(int i : nums)sum+=i;
        if(sum%2!=0)return false;
        sum/=2;
        Boolean[][] dp = new Boolean[nums.length][sum+1];
        return solve(0,sum,nums,dp);

    }

    private boolean solve(int idx, int sum, int[] nums, Boolean[][] dp){
        if(idx==nums.length){
            return sum==0;
        }
        if(sum==0)return true;
        if(sum<0)return false;
        if(dp[idx][sum]!=null){
            return dp[idx][sum];
        }
        boolean take = false, notTake = false;

        take = solve(idx+1,sum-nums[idx],nums,dp);
        notTake = solve(idx+1,sum,nums,dp);

        return dp[idx][sum] = take || notTake;
    }
}
