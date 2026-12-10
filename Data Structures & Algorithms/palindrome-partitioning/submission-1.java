class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        solve(0,s,res,new ArrayList<>());
        return res;
    }

    private boolean isPalindrome(String s){
        int i = 0, j = s.length()-1;
        while(i<=j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    private void solve(int idx, String s, List<List<String>> res, List<String> subres){
        if(idx==s.length()){
            if(!res.contains(subres))res.add(new ArrayList<>(subres));
            return;
        }

        for(int i = idx; i < s.length(); i++){
            String str = s.substring(idx,i+1);
            if(isPalindrome(str)){
                subres.add(str);
                solve(i+1,s,res,subres);
                subres.remove(subres.size()-1);
            }
        }
    }
}
