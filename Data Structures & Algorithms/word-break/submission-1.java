class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Boolean[] dp = new Boolean[s.length()]; 
        return solve(0, s, wordDict, dp);
    }

    private boolean solve(int idx, String s, List<String> wordDict, Boolean[] dp){
        if(idx==s.length()){
            return true;
        }

        if(dp[idx]!=null){
            return dp[idx];
        }
        for(int i = idx; i < s.length(); i++){
            String sub = s.substring(idx,i+1);
            if(wordDict.contains(sub)){
                if(solve(i+1,s,wordDict,dp)){
                    return dp[idx] = true;
                }
            }
        }

        return dp[idx] = false;
    }
}
