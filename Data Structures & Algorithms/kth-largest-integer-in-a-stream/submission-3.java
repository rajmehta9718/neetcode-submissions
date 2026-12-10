class KthLargest {
    PriorityQueue<Integer> minheap;
    private int k;
    public KthLargest(int k, int[] nums) {
        this.k=k;
        minheap = new PriorityQueue<>();
        for(int i : nums){
            if(minheap.size()==k){
             if(i>minheap.peek()){
                minheap.poll();
                minheap.add(i);
             }
            }else{
                minheap.add(i);
            }
        }
    }
    
    public int add(int val) {
        if(minheap.size()==k){
            if(val > minheap.peek()){
            minheap.poll();
            minheap.add(val);
            }
        }else{
            minheap.add(val);
        }
        return minheap.peek();
    }
}
