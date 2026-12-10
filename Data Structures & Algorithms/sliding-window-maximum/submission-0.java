class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> deque = new ArrayDeque<>();
        int i = 0, j = 0;
        int[] res = new int[nums.length-k+1];
        while(j < nums.length){
            while(!deque.isEmpty() && nums[deque.peekLast()]<=nums[j]){
                deque.pollLast();
            }
            deque.addLast(j);

            if(j-i+1==k){
                res[i]=nums[deque.peekFirst()];
                if(deque.peekFirst()==i){
                    deque.pollFirst();
                }
                i++;
            }
            j++;
        }
        return res;
    }
}