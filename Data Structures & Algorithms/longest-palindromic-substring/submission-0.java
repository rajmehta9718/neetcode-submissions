class Solution {
    public String longestPalindrome(String s) {
        int maxLength = 0;
        String longest = "";
        String str1 = "", str2 = "";
        for (int i = 0; i < s.length(); i++) {
            str1 = expand(s, i, i);
            if (str1.length() > maxLength) {
                longest = str1;
                maxLength = str1.length();
            }
            str2 = expand(s, i, i + 1);
            if (str2.length() > maxLength) {
                longest = str2;
                maxLength = str2.length();
            }
        }
        return longest;
    }

    public String expand(String s, int i, int j) {
        if (j >= s.length())
            return s.substring(i);
        if (s.charAt(i) != s.charAt(j))
            return "";
        while ((i - 1) >= 0 && (j + 1) < s.length() && s.charAt(i - 1) == s.charAt(j + 1)) {
            i--;
            j++;
        }
        return s.substring(i, j + 1);
    }
}