class Solution {
    public int minDistance(String word1, String word2) {
        return (int)solve(0,0,word1,word2);
    }

    private long solve(int idx1, int idx2, String word1, String word2){
        if(idx2==word2.length()){
            return word1.length() - idx1;
        }

        if(idx1==word1.length()){
            return word2.length() - idx2;
        }
        long noAction = Integer.MAX_VALUE, insert = Integer.MAX_VALUE, delete = Integer.MAX_VALUE, replace = Integer.MAX_VALUE;
        if(word1.charAt(idx1)==word2.charAt(idx2)){
            noAction = 0 + solve(idx1+1,idx2+1,word1,word2);
        } else{
            insert = 1 + solve(idx1,idx2+1,word1,word2);
            delete = 1 + solve(idx1+1,idx2,word1,word2);
            replace = 1 + solve(idx1+1,idx2+1,word1,word2);
        }

        return Math.min(Math.min(noAction,insert),Math.min(delete,replace));
    }
}
