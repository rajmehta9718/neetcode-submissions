class Solution {
    public int climbStairs(int n) {
        if(n == 0 || n == 1 || n == 2){
            return n;
        }

        int prev = 2;
        int prevprev = 1;
        for(int i = 3; i <= n; i++){
            int newprev = 0;
            newprev+= prev;
            newprev+= prevprev;
            int temp = prev;
            prev = newprev;
            prevprev = temp;
        }   
        
        return prev;
    }
}
