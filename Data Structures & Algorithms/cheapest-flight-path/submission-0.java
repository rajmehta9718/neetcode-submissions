class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        // Adjacency list
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for (int[] f : flights) {
            adj.get(f[0]).add(new int[]{f[1], f[2]});
        }

        // pq state: {cost, node, stops}
        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        pq.add(new int[]{0, src, 0});

        int[][] dist = new int[n][k + 2];
        for (int i = 0; i < n; i++)
            Arrays.fill(dist[i], Integer.MAX_VALUE);

        dist[src][0] = 0;

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int cost = cur[0];
            int node = cur[1];
            int stops = cur[2];

            if (node == dst) return cost;
            if (stops > k) continue;

            for (int[] nei : adj.get(node)) {
                int next = nei[0];
                int price = nei[1];

                if (cost + price < dist[next][stops + 1]) {
                    dist[next][stops + 1] = cost + price;
                    pq.add(new int[]{cost + price, next, stops + 1});
                }
            }
        }

        return -1;
    }
}
