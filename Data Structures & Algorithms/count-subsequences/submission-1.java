class Solution {
    public int numDistinct(String s, String t) {
        int[][] memo = new int[s.length()][t.length()];
        for(int[] arr : memo)Arrays.fill(arr,-1);
        return solve(0,0,s,t,memo);
    }

    private int solve(int s1, int t1, String s, String t, int[][] memo){
        if(t1 == t.length()){
            return 1;
        }

        if(s1==s.length()){
            return 0;
        }

        if(memo[s1][t1]!=-1){
            return memo[s1][t1];
        }
        int sameSkip = 0;
        int sameOne = 0;
        if(s.charAt(s1)==t.charAt(t1)){
           sameSkip += solve(s1+1, t1, s, t, memo);
           sameOne += solve(s1+1, t1+1, s, t, memo);
           return memo[s1][t1] = sameSkip + sameOne;
        }else{
           return memo[s1][t1] = solve(s1+1,t1,s,t, memo);
        }
    }
}
