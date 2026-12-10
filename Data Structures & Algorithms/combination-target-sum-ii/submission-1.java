class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        solve(0,candidates,target,res,new ArrayList<>());
        return res;
    }

    public void solve(int idx,int[] candidates, int target, List<List<Integer>> res, List<Integer> subres){
        if(target==0){
            res.add(new ArrayList<>(subres));
            return;
        }

        for(int i = idx; i < candidates.length && candidates[i]<=target; i++){
            if(i>idx && candidates[i]==candidates[i-1]){
                continue;
            }
            subres.add(candidates[i]);
            solve(i+1,candidates,target-candidates[i],res,subres);
            subres.remove(subres.size()-1);
        }
    }
}
