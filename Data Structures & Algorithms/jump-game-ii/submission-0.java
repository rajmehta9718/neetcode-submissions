class Solution {
    public int jump(int[] nums) {
    int jumps = 0;
      if(nums.length == 1)return 0;

        int j = nums.length-1;
        int i = nums.length-2;

        while(j>0){

            int nextJ = j;
            while(i>=0){
                if(i+nums[i]>=j){
                    nextJ = i;
                }
                i--;
            }

            jumps++;
            j = nextJ;
            i = j-1;
        }

        return jumps;   
    }
}
