class KthLargest {
    PriorityQueue<Integer> minheap;
    int k;
    public KthLargest(int k, int[] nums) {
        minheap = new PriorityQueue<>();
        this.k=k;
        for(int i : nums){
            minheap.add(i);
            if(minheap.size() > k){
                minheap.poll();
            }
        }
    }
    
    public int add(int val) {
        minheap.add(val);
        if(minheap.size()>k) minheap.poll();
        return minheap.peek();
    }
}
