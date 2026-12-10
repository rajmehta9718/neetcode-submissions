class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
       
       int prevprev = nums[0];
       if(n==1){
        return prevprev;
       }
       int prev = Math.max(nums[0],nums[1]);
       if(n==2){
        return prev;
       }
       for(int i = 2; i < nums.length; i++){
        int newprev = 0;
        newprev = Math.max(nums[i]+prevprev, prev);
        int temp = prev;
        prev = newprev;
        prevprev = temp;
       }

       return prev;
    }

    
}
