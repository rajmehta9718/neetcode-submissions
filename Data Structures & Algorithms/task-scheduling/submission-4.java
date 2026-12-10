class Solution {
    public int leastInterval(char[] tasks, int n) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        int[] buffer = new int[26];
        for(char ch : tasks)buffer[ch-'A']++;

        int i = 25;
        for (int count : buffer) {
            if (count > 0) {
                pq.add(count);
            }
        }

        
        int res = 0;
        while(!pq.isEmpty()){
        List<Integer> list = new ArrayList<>();
        	int x = 0;
            int counter = 0;
        	while(counter<=n){
        		if(!pq.isEmpty()){
        			list.add(pq.poll()-1);
        		x++;
        		}
                counter++;
        	}

        	for(int element : list){
        	if(element>0)pq.add(element);
        	}

        	res+= !pq.isEmpty() ? n+1 : x;
        }

        return res;

    }
}
