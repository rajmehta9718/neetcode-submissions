class Solution {
    public int maxSubArray(int[] nums) {
        int res = Integer.MIN_VALUE;
        int sum = 0;
        for(int i : nums){
            sum+=i;

            res = Math.max(sum,res);
            if(sum<0){
            sum = 0;
            }
        }

        return res;
    }
}
