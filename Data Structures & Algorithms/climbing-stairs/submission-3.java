class Solution {
    public int climbStairs(int n) {
        
        return solve(n);
    }

    private int solve(int idx){
        if(idx == 0 || idx == 1 || idx == 2){
            return idx;
        }

        int ways = 0;
        ways += solve(idx-1);
        ways += solve(idx-2);

        return ways;
    }
}
