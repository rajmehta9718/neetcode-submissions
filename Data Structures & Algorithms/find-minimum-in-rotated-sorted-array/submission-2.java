class Solution {
    public int findMin(int[] nums) {
       int i = 0, j = nums.length-1;
       while(i<=j){
        int mid = (i+j)/2;
        if(nums[i]<=nums[mid]){
            if(nums[i]>nums[j]){
                i = mid+1;
            }else{
                return nums[i];
            }
        }else{
           j=mid;
        }
       }
       return -1; 
    }
}
