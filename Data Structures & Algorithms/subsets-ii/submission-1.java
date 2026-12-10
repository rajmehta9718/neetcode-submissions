class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
          List<List<Integer>> res = new ArrayList<>();
          Arrays.sort(nums);
          solve(0,nums,res,new ArrayList<>());
          return res;      
    }

    private void solve(int idx, int[] nums, List<List<Integer>> res, List<Integer> list){
        res.add(new ArrayList<>(list));
        for(int i = idx; i < nums.length; i++){
            if(i>idx && nums[i]==nums[i-1]){
            continue;
            }
            list.add(nums[i]);
            solve(i+1,nums,res,list);
            list.remove(list.size()-1);
        }
    }
}