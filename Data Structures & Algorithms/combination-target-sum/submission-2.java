class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        solve(0, target, nums, res, new ArrayList<>());
        return res;
    }

    public void solve(int idx, int target, int[] nums, List<List<Integer>> res, List<Integer> subres){
        if(target == 0){
            res.add(new ArrayList<>(subres));
            return;
        }

        for(int i = idx; i < nums.length && nums[idx]<=target; i++){
            subres.add(nums[i]);
            solve(i,target-nums[i],nums,res,subres);
            subres.remove(subres.size()-1);
        }
    }
}
