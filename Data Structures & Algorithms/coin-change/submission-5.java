class Solution {
    public int coinChange(int[] coins, int amount) {
        Arrays.sort(coins);
        long[][] dp = new long[coins.length][amount+1];
        for(long[] arr : dp) Arrays.fill(arr,-1);
        int res = (int)solve(coins.length-1,coins,amount,dp);
        return res == Integer.MAX_VALUE ? -1 : res;
    }

    private long solve(int idx, int[] coins, int amount, long[][] dp){
        if(idx < 0){
            if(amount==0){
                return 0;
            }
            else return Integer.MAX_VALUE;
        }

        if(amount == 0){
            return 0;
        }
        if(amount<0){
            return Integer.MAX_VALUE;
        }

        if(dp[idx][amount]!=-1){
        return dp[idx][amount];
        }
        long take = Integer.MAX_VALUE;
        long notTake = Integer.MAX_VALUE;
        
        take = 1 + solve(idx,coins,amount-coins[idx],dp);
        notTake = 0 + solve(idx-1,coins,amount,dp);
            return dp[idx][amount] = Math.min(take,notTake);
        }
}
