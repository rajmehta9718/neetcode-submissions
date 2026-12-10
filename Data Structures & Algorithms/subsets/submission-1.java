class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        solve(0,nums,res,new ArrayList<>());
        return res;
    }

    private void solve(int idx, int[] nums, List<List<Integer>> res, List<Integer> subres){
        if(idx == nums.length){
            res.add(new ArrayList<>(subres));
            return;
        }

        subres.add(nums[idx]);
        solve(idx+1,nums,res,subres);
        subres.remove(subres.size()-1);
        solve(idx+1,nums,res,subres);
    }
}
