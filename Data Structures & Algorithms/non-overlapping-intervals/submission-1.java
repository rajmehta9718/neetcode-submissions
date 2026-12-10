class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b)->a[1]-b[1]);
        int res = 0;
        int prevEnd = Integer.MIN_VALUE;
        for(int[] interval : intervals){
            if(interval[0]<prevEnd){
                res++;
            }
            else prevEnd = interval[1];  
        }
        return res;
    }
} 