class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {

      int[][] q = new int[queries.length][2];

      for(int i = 0; i < queries.length; i++){
        q[i][0] = queries[i];
        q[i][1] = i;
      }

      Arrays.sort(q, (a,b) -> a[0]-b[0]);
      int[] res = new int[queries.length];
      PriorityQueue<int[]> minheap = new PriorityQueue<>((a,b)->a[0]-b[0]);
      Arrays.sort(intervals, (a,b)-> a[0]-b[0]);
      int idx = 0;
      for(int[] query : q){
        int val = query[0];
        int i = query[1];
        while(idx<intervals.length && intervals[idx][0]<=val){
            minheap.offer(new int[]{intervals[idx][1]-intervals[idx][0]+1,intervals[idx][1]});
            idx++;
        }

        while(!minheap.isEmpty() && minheap.peek()[1]<val){
            minheap.poll();
        }

        res[i] = minheap.isEmpty() ? -1 : minheap.peek()[0];
      }
      return res;
      

    }
}
