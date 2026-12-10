class Solution {
    public int countSubstrings(String s) {
        int count = 0;
        for(int i = 0; i < s.length(); i++){
            count+= find(i,i,s);
            count+= find(i,i+1,s);
        }
        return count;
    }

    private int find(int i, int j, String s){
        
        if(j>=s.length()){
            return 0;
        }
        if(s.charAt(i)!=s.charAt(j)){
            return 0;
        }
        int count = 1;
        while((i-1)>=0 && (j+1)<s.length() && s.charAt(i-1)==s.charAt(j+1)){
            i--;
            j++;
            count++;
        }

        return count;
    }
}