class MedianFinder {
    PriorityQueue<Integer> maxheap;
    PriorityQueue<Integer> minheap;
    public MedianFinder() {
      maxheap = new PriorityQueue<>(Collections.reverseOrder());
      minheap = new PriorityQueue<>(); 
    }
    
    public void addNum(int num) {
            maxheap.add(num);
            if(maxheap.size()-minheap.size() > 1 || !minheap.isEmpty() && maxheap.peek() > minheap.peek()){
                minheap.add(maxheap.poll());
            }
            if(minheap.size()-maxheap.size() > 1){
                maxheap.add(minheap.poll());
            }
    }
    
    public double findMedian() {
        if(maxheap.size()==minheap.size()){
            return (double) (minheap.peek()+maxheap.peek())/2.0; 
        }
        else if(maxheap.size()>minheap.size()){
            return maxheap.peek();
        }else{
            return minheap.peek();
        }
    }
}
