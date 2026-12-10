class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int[] minCost = new int[cost.length];
        int n=cost.length;
        minCost[0]=0;
        minCost[1]=0;
        
		for( int i=2; i< n; i++){
            minCost[i]= Math.min(cost[i-1]+minCost[i-1],cost[i-2]+minCost[i-2]);
        }
        return Math.min(cost[n-1]+minCost[n-1],cost[n-2]+minCost[n-2]);
    }
}