class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        
        int[] res = new int[queries.length];
        int[][] queryset = new int[queries.length][2];

        for(int i = 0; i < queries.length; i++){
            queryset[i][0] = queries[i];
            queryset[i][1] = i;
        }

        Arrays.sort(queryset, (a,b) -> a[0] - b[0]);

        PriorityQueue<int[]> minheap = new PriorityQueue<>((a,b)-> a[0]-b[0]);
        Arrays.sort(intervals, (a,b) -> a[0]-b[0]);

        int i = 0;
        for(int[] query : queryset){

            while(i<intervals.length && intervals[i][0]<=query[0]){
                minheap.offer(new int[]{intervals[i][1]-intervals[i][0]+1,intervals[i][1]});
                i++;
            }

            while(!minheap.isEmpty() && minheap.peek()[1]<query[0]){
                minheap.poll();
            }

            res[query[1]] = minheap.isEmpty() ? -1 : minheap.peek()[0];
        }

        return res;
    }

}

