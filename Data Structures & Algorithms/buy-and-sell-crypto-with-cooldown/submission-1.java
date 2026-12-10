class Solution {
    public int maxProfit(int[] prices) {
        return solve(0, 0, 0, false, prices);
    }

    private int solve(int idx, int buysell, int buyprice, boolean coolDown, int[] prices){
        if(idx==prices.length){

            return 0;
        }

        int buythis = 0;
        int skipbuy = 0;
        int maxbuy = 0;

        if(buysell == 0){

            buythis = (-1 * prices[idx]) + solve(idx+1, 1, prices[idx], false, prices);
            skipbuy = solve(idx+1, 0, 0, false, prices);

            maxbuy = Math.max(buythis,skipbuy);
        } else{

            if(coolDown){
                return solve(idx+1, 0, 0, false, prices);
            }
            else{

            if(prices[idx] > buyprice){

            return Math.max(prices[idx] + solve(idx+1, 1, 0, true, prices),solve(idx+1, 1, buyprice, false, prices));
            }
            else return solve(idx+1, 1, buyprice, false, prices);
            }

            
        }

        return maxbuy;
    }
}
