class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxheap = new PriorityQueue<>(Collections.reverseOrder());
        for(int i : stones)maxheap.add(i);
        int a = 0, b = 0;
        while(!maxheap.isEmpty()){
            a = maxheap.poll();
            if(maxheap.isEmpty())return a;
            b = maxheap.poll();
            if(a==b)continue;
            else if(a<b)maxheap.add(b-a);
            else maxheap.add(a-b);
        }
        return 0;
    }
}
