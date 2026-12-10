class Solution {
    public int change(int amount, int[] coins) {
        int[][] dp = new int[coins.length][amount+1];
        for(int[] arr : dp)Arrays.fill(arr,-1);
        return solve(0, amount, coins, dp);
    }

    private int solve(int idx, int amount, int[] coins, int[][] dp){

        if(idx == coins.length){
            if(amount==0){
                return 1;
            }
            else return 0;
        }

        if(amount == 0){
            return 1;
        }

        if(amount < 0){
            return 0;
        }

        if(dp[idx][amount]!=-1){
        return dp[idx][amount];
        }

        int take = 0, notTake = 0;
        take = solve(idx,amount-coins[idx],coins,dp);
        notTake = solve(idx+1, amount, coins,dp);
        return dp[idx][amount] = take + notTake;
    }
}
