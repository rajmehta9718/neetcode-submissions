class Solution {
    public int[] productExceptSelf(int[] nums) {
        if(nums.length==1 || nums.length==0)return new int[]{1};
        int[] leftProd = new int[nums.length];
        int[] rightProd = new int[nums.length];
        int lp = 1, rp = 1;
        for(int i = 0; i < nums.length; i++){
            lp*=nums[i];
            rp*=nums[nums.length-i-1];
            leftProd[i]=lp;
            rightProd[nums.length-i-1]=rp;
        }

        int[] res = new int[nums.length];
        res[0]=rightProd[1];
        res[res.length-1]=leftProd[res.length-2];
        for(int j = 1; j < res.length-1; j++){
            res[j]=leftProd[j-1]*rightProd[j+1];
        }
        return res;
    }
}  
