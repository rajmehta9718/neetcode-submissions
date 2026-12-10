class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        Boolean[][][] dp = new Boolean[s1.length()+1][s2.length()+1][s3.length()+1];
        return solve(0,0,0,s1,s2,s3,dp);
    }

    private boolean solve(int idx1, int idx2, int idx3, String s1, String s2, String s3, Boolean[][][] dp){

        if(idx3 == s3.length()){
            return (idx1 == s1.length() && idx2 == s2.length());
        }

        if(idx1 == s1.length() && idx2 == s2.length()){
            return false;
        }

        if(dp[idx1][idx2][idx3]!=null){
            return dp[idx1][idx2][idx3];
        }
        boolean takes1 = false;
        boolean takes2 = false;
        if(idx1<s1.length() && s1.charAt(idx1) == s3.charAt(idx3)){
            takes1 = solve(idx1+1,idx2,idx3+1,s1,s2,s3,dp);
        }
        if(idx2<s2.length() && s2.charAt(idx2) == s3.charAt(idx3)){
            takes2 = solve(idx1,idx2+1,idx3+1,s1,s2,s3,dp);
        }
        return dp[idx1][idx2][idx3] = takes1 || takes2;
    }
}
