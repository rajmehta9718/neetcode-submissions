class Solution {
    public boolean isPalindrome(String s) {
        int i = 0, j = s.length()-1;
        char[] chArr = s.toCharArray();
        while(i<j){
            while(i<=j && !Character.isLetterOrDigit(chArr[i]))i++;
            if(j<=i)return true;
            while(i<=j && !Character.isLetterOrDigit(chArr[j]))j--;
            if(j<=i)return true;
            char chari = chArr[i];
            char charj = chArr[j];
            if(Character.isLetter(chari)) chari = Character.toLowerCase(chari);
            if(Character.isLetter(charj)) charj = Character.toLowerCase(charj);
            if(chari!=charj)return false;
            i++;
            j--;
        }
        return true;
    }

}
