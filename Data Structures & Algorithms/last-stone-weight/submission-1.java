class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxheap = new PriorityQueue<>(Collections.reverseOrder());
        for(int i : stones){
            maxheap.add(i);
        }

        while(!maxheap.isEmpty()){
            int s1 = maxheap.poll();
            if(maxheap.isEmpty()){
                return s1;
            }
            int s2 = maxheap.poll();
            if(s1==s2){
                continue;
            }
            else {
                maxheap.add(Math.abs(s1-s2));
            }
        }

        return 0;
    }
}
