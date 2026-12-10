class Solution {
    public String longestPalindrome(String s) {
        String longestStr = "";
        int longlen = 0;
        for(int i = 0; i < s.length(); i++){
            String s1 = find(i,i,s);
            String s2 = find(i,i+1,s);

            if(s1.length() > longlen){
                longlen = s1.length();
                longestStr = s1;
            }

            if(s2.length() > longlen){
                longlen = s2.length();
                longestStr = s2;
            }
            
        }
        return longestStr;
    }

    private String find(int i, int j, String s){
        if(j>=s.length()){
            return "";
        }
        if(s.charAt(i)!=s.charAt(j)){
            return "";
        }

        while((i-1)>=0 && (j+1)<s.length() && s.charAt(i-1)==s.charAt(j+1)){
            i--;
            j++;
        }

        return s.substring(i,j+1);
    }
}
