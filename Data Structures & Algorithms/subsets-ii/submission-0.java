class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
    List<List<Integer>> res = new ArrayList<>();
        solve(0,nums,new ArrayList<>(),res);
        return res;
    }

    public void solve(int i, int[] nums, List<Integer> list, List<List<Integer>> res){
    	if(i==nums.length){
            Collections.sort(list);
    		if(!res.contains(list))res.add(new ArrayList<>(list));
    		return;
    	}
    		list.add(nums[i]);
    		solve(i+1, nums, list,res);
    		list.remove(list.size()-1);
    		solve(i+1, nums, list,res);
    }
}
