class Solution {
      Set<Integer> colSet = new HashSet<>();
      Set<Integer> rowSet = new HashSet<>();
      Set<Integer> diagSet = new HashSet<>();
      Set<Integer> antiSet = new HashSet<>();
    public List<List<String>> solveNQueens(int n) {
      List<List<String>> res = new ArrayList<>();
      
      solve(0,n,res,new ArrayList<>());
      return res;  
    }

    private void solve(int idx, int n, List<List<String>> res, List<String> list){
      if(idx == n){
        res.add(new ArrayList<>(list));
      }

      for(int i = 0; i < n; i++){
        if(colSet.contains(i) || rowSet.contains(idx) || diagSet.contains(i+idx) || antiSet.contains(i-idx)){
          continue;
        }
        StringBuilder sb = new StringBuilder();
        for(int x = 0; x < n; x++){
          if(x==i){
            sb.append('Q');
          }else{
            sb.append('.');
          }
        }
        list.add(sb.toString());
        colSet.add(i);
        rowSet.add(idx);
        diagSet.add(i+idx);
        antiSet.add(i-idx);
        solve(idx+1,n,res,list);
        list.remove(list.size()-1);
        colSet.remove(i);
        rowSet.remove(idx);
        diagSet.remove(i+idx);
        antiSet.remove(i-idx);
      }
    }
}
