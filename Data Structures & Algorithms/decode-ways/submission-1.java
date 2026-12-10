class Solution {
    public int numDecodings(String s) {
       int count = 0;
       int[] map = new int[27];
       Arrays.fill(map,1);
       map[0]=0;
       int[] dp = new int[s.length()];
       Arrays.fill(dp,-1);
       return solve(0, map, s, dp); 
    }

    public int solve(int idx, int[] map, String s, int[] dp){
        if(idx==s.length()){
            return 1;
        }

        if(dp[idx]!=-1){
            return dp[idx];
        }
        int count = 0;

        for(int i = idx; i < s.length(); i++){
            String sub = s.substring(idx,i+1);
            int num = Integer.parseInt(sub);
            if(num==0 || num>26){
                break;
            }
            if(map[num]==1){
               count+= solve(i+1,map,s,dp);
            }

        }
        return dp[idx] = count;
    }

}
