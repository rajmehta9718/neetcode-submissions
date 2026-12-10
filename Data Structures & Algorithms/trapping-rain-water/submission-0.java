class Solution {
    public int trap(int[] height) {
        int leftMax = height[0];
        int rightMax = height[height.length-1];
        int trapped = 0;
        int i = 0, j = height.length-1;
        while(i<j){
            if(leftMax<=rightMax){
                trapped+=(leftMax-height[i]);
                i++;
                leftMax = Math.max(leftMax,height[i]);
            }
            else{
                trapped+=(rightMax-height[j]);
                j--;
                rightMax = Math.max(rightMax,height[j]);
            }
        }
        return trapped;
    }
}
