class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        solve(0, nums, new ArrayList<>(), res);
        return res;
    }

    public void solve(int idx, int[] nums, List<Integer> list, List<List<Integer>> res){
        if(idx==nums.length){
            res.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[idx]);
        solve(idx+1,nums,list,res);
        list.remove(list.size()-1);
        solve(idx+1,nums,list,res);
    }
}
