class Solution {
    public List<String> letterCombinations(String digits) {
      if(digits==""){
        return new ArrayList<>();
      }
      List<String> res = new ArrayList<>();

      Map<Integer,String> map= new HashMap<>();
      map.put(2,"abc");
      map.put(3,"def");
      map.put(4,"ghi");
      map.put(5,"jkl");
      map.put(6,"mno");
      map.put(7,"pqrs");
      map.put(8,"tuv");
      map.put(9,"wxyz");
      solve(0,res,new StringBuilder(),digits,map);
      return res;
    }

    private void solve(int idx, List<String> res, StringBuilder sb, String digits, Map<Integer,String> map){
        if(idx==digits.length()){
          res.add(sb.toString());
          return;
        }

        for(int i = 0; i < map.get(digits.charAt(idx)-'0').length(); i++){
          sb.append(map.get(digits.charAt(idx)-'0').charAt(i));
          solve(idx+1,res,sb,digits,map);
          sb.deleteCharAt(sb.length()-1);
        }
    }
}
