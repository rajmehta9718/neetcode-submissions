class Solution {
    public boolean isAnagram(String s, String t) {
     int[] arr = new int[26];
     
     for(char c : s.toCharArray())arr[c-'a']++;
     for(char ch : t.toCharArray())arr[ch-'a']--;
     for(int i : arr){
        if(i!=0)return false;
     }
     return true;
    }
}
