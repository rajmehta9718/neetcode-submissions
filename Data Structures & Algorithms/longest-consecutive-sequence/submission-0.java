class Solution {
    public int longestConsecutive(int[] nums) {
        int maxLen = 0;

        Set<Integer> set = new HashSet<>();
        for(int i : nums)set.add(i);
        
        int size = 0;
        for(int i : nums){
            if(!set.contains(i) || set.contains(i+1))continue;
            size = 0;
            while(set.contains(i)){
                set.remove(i);
                i--;
                size++;
            }

            maxLen = Math.max(size,maxLen);
        }
        return maxLen;
    }
}
