class Solution {
    public boolean canJump(int[] nums) {
        if(nums.length == 1)return true;

        int j = nums.length-1;
        int i = nums.length-2;

        while(j>0){

            while(i>=0 && i+nums[i]<j){
                i--;
            }

            if(i<0){
            return false;
            }

            j = i;
            i = j-1;
        }

        return true;
    }
}
