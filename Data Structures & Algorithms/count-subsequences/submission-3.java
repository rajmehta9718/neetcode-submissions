class Solution {
    public int numDistinct(String s, String t) {
        int[] temp = new int[t.length()+1];

        temp[t.length()] = 1;
        

        for(int s1 = s.length()-1; s1>=0; s1--){
            int[] dp = new int[t.length()+1];
            dp[t.length()] = 1;
            for(int t1 = t.length()-1; t1>=0; t1--){

            int sameSkip = 0;
            int sameOne = 0;
            if(s.charAt(s1)==t.charAt(t1)){
            sameSkip += temp[t1];
            sameOne += temp[t1+1];
            dp[t1] = sameSkip + sameOne;
            }else{
            dp[t1] = temp[t1];
            }
            }
            
            temp = dp;
        }

        return temp[0];
    }
}
