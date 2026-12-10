class Solution {
    public int minDistance(String word1, String word2) {
        long[][] dp = new long[word1.length()][word2.length()];
        for(long[] arr : dp){
            Arrays.fill(arr,-1);
        }
        return (int)solve(0,0,word1,word2,dp);
    }

    private long solve(int idx1, int idx2, String word1, String word2, long[][] dp){
        if(idx2==word2.length()){
            return word1.length() - idx1;
        }

        if(idx1==word1.length()){
            return word2.length() - idx2;
        }

        if(dp[idx1][idx2]!=-1){
            return dp[idx1][idx2];
        }

        long noAction = Integer.MAX_VALUE, insert = Integer.MAX_VALUE, delete = Integer.MAX_VALUE, replace = Integer.MAX_VALUE;
        if(word1.charAt(idx1)==word2.charAt(idx2)){
            noAction = 0 + solve(idx1+1,idx2+1,word1,word2,dp);
        } else{
            insert = 1 + solve(idx1,idx2+1,word1,word2,dp);
            delete = 1 + solve(idx1+1,idx2,word1,word2,dp);
            replace = 1 + solve(idx1+1,idx2+1,word1,word2,dp);
        }

        return dp[idx1][idx2] = Math.min(Math.min(noAction,insert),Math.min(delete,replace));
    }
}
