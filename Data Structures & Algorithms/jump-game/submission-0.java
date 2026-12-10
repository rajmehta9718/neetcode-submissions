class Solution {
    public boolean canJump(int[] nums) {
       if(nums.length==1)return true;

int current = nums.length-1;
int i = nums.length-2;

    while(i>=0){
        if(i+nums[i]>=current)current = i;
        i--;
        if(i<0 && current==0)return true;
    }
    return false;
 
    }
}
