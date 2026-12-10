class Solution {
    public List<List<String>> partition(String s){
         List<List<String>> res = new ArrayList<>();
         solve(0,s,"", new ArrayList<>(),res);
         return res;
    }

    public boolean isPalindrome(String x){
        int i = 0, j = x.length()-1;
        while(i<j){
            if(x.charAt(i)!=x.charAt(j))return false;
            i++;
            j--;
        }
        return true;
    }

    public void solve(int idx, String s, String x, List<String> list, List<List<String>> res){
        if(idx==s.length()){
                res.add(new ArrayList<>(list));
                return;
            }
        for(int i = idx; i < s.length(); i++){
            
            x = s.substring(idx,i+1);
            if(isPalindrome(x)){
            list.add(x);   
        }
        else continue;
            solve(i+1,s,x,list,res);
            list.remove(list.size()-1);
            
        }
    }
}
