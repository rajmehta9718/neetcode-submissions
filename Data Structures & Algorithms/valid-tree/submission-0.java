class Pair {
    int element, parent;

    public Pair(int element, int parent) {
        this.element = element;
        this.parent = parent;
    }
}

class Solution {
    public boolean validTree(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        int i = 0;
        while (i < n) {
            adj.add(new ArrayList<>());
            i++;
        }

        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        Queue<Pair> queue = new LinkedList<>();
        queue.add(new Pair(0, -1));
        boolean[] visited = new boolean[n];
        visited[0] = true;
        int count = 0;
        while (!queue.isEmpty()) {
            Pair popped = queue.poll();
            count++;
            visited[popped.element] = true;
            for (int v : adj.get(popped.element)) {
                if (!visited[v]) {
                    visited[v] = true;
                    queue.add(new Pair(v, popped.element));
                } else {
                    if (v != popped.parent)
                        return false;
                }
            }
        }

        return count==n;
    }
}
