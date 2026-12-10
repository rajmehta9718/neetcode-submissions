
class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        for (char task : tasks) {
            freq[task - 'A']++;
        }
        
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int count : freq) {
            if (count > 0) {
                pq.add(count);
            }
        }
        
        int totalIntervals = 0;
        
        while (!pq.isEmpty()) {
            List<Integer> temp = new ArrayList<>();
            int intervals = 0;
            
            // Process up to (n + 1) tasks in one cycle
            for (int i = 0; i <= n; i++) {
                if (!pq.isEmpty()) {
                    temp.add(pq.poll() - 1);
                    intervals++;
                }
            }
            
            // Re-add remaining tasks to the queue
            for (int remaining : temp) {
                if (remaining > 0) {
                    pq.add(remaining);
                }
            }
            
            // Add idle time if the queue isn't empty
            totalIntervals += !pq.isEmpty() ? n + 1 : intervals;
        }
        
        return totalIntervals;
    }
}
