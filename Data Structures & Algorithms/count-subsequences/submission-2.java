class Solution {
    public int numDistinct(String s, String t) {
        int[][] dp = new int[s.length()+1][t.length()+1];

        for(int i = 0; i <= s.length(); i++){
            dp[i][t.length()] = 1;
        }

        for(int s1 = s.length()-1; s1>=0; s1--){
            for(int t1 = t.length()-1; t1>=0; t1--){

            int sameSkip = 0;
            int sameOne = 0;
            if(s.charAt(s1)==t.charAt(t1)){
            sameSkip += dp[s1+1][t1];
            sameOne += dp[s1+1][t1+1];
            dp[s1][t1] = sameSkip + sameOne;
            }else{
            dp[s1][t1] = dp[s1+1][t1];
            }
            }
        }

        return dp[0][0];
    }
}
