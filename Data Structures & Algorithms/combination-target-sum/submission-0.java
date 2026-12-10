class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
    	Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        solve(0,nums,new ArrayList<>(),res,target);
        return res;
    }

    public void solve(int idx, int[] nums, List<Integer> list, List<List<Integer>> res, int target){
    	if(target==0){
    		res.add(new ArrayList<>(list));
    	}
    	for(int i = idx; i < nums.length && nums[i]<=target; i++){
    		list.add(nums[i]);
    		solve(i,nums,list,res,target-nums[i]);
    		list.remove(list.size()-1);
    	}
    }
}
