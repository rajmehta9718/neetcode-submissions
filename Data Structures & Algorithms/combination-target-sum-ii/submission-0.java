class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
       Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        solve(0,candidates,new ArrayList<>(),res,target);
        return res;
    }

    public void solve(int idx, int[] nums, List<Integer> list, List<List<Integer>> res, int target){
    	if(target==0){
    		res.add(new ArrayList<>(list));
    	}
    	for(int i = idx; i < nums.length && nums[i]<=target; i++){
    		if(i!=idx && i>0 && nums[i]==nums[i-1])continue;
    		list.add(nums[i]);
    		solve(i+1,nums,list,res,target-nums[i]);
    		list.remove(list.size()-1);
    	}
    }
}
