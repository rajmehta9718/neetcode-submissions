class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int[][] dp = new int[nums.length][2001];
        for(int[] arr : dp){
            Arrays.fill(arr,-1);
        }
        return solve(0, target, nums, dp);
    }

    private int solve(int idx, int target, int[] nums, int[][] dp){
        if(idx == nums.length){
            if(target == 0)
            {
            return 1;
            }
            else return 0;
        }

        if(dp[idx][target+1000]!=-1){
            return dp[idx][target+1000];
        }

        int add = 0, subtract = 0;

        add = solve(idx+1,target-nums[idx],nums,dp);
        subtract = solve(idx+1,target+nums[idx],nums,dp);

        return dp[idx][target+1000] = add+subtract;
    }
}
