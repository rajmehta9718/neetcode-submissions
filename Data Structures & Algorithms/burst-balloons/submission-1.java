class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] newnum = new int[n+2];

        for(int i = 0; i < nums.length; i++){
            newnum[i+1] = nums[i];
        }
        newnum[0]=1;
        newnum[n+1]=1;
        int[][] memo = new int[n+2][n+2];
        for(int[] row : memo) Arrays.fill(row, -1);
        return solve(0, n+1, newnum, memo);
    }

    private int solve(int l, int r, int[] newnum, int[][] memo){

        if(l+1==r){
            return 0;
        }

        if(memo[l][r]!=-1)return memo[l][r];
        int best = 0;
        for(int k = l+1; k<r; k++){
            best = Math.max(best, solve(l,k,newnum,memo) + solve(k,r,newnum,memo) + newnum[l] * newnum[k] * newnum[r]);

        }

        return memo[l][r] = best;
    }
}