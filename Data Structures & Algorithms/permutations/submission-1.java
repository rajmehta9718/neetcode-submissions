class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        solve(nums,res,new ArrayList<>());
        return res;
    }

    private void solve(int[] nums, List<List<Integer>> res, List<Integer> list){
        if(list.size()==nums.length){
            res.add(new ArrayList<>(list));
        }

        for(int i = 0; i < nums.length; i++){
            if(list.contains(nums[i])){
                continue;
            }
            list.add(nums[i]);
            solve(nums,res,list);
            list.remove(list.size()-1);
        }
    }
}
