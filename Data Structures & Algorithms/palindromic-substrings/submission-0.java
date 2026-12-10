class Solution {
    public int countSubstrings(String s) {
        int count = 0;
        for(int i = 0; i < s.length(); i++){
            count+=expandFromMiddle(s,i,i);
            count+=expandFromMiddle(s,i,i+1);
        }
        return count;
    }

    public int expandFromMiddle(String s, int i, int j){
        if(j>=s.length())return 0;
        int count = 0;
        if(s.charAt(i)==s.charAt(j))count = 1;
        else return 0;
        while(i>0 && j<s.length()-1 && s.charAt(--i)==s.charAt(++j)){
            count++;
        }
        return count;
    }
}