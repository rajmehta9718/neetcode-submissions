class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adjacencyList = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adjacencyList.add(new ArrayList<>());
        }

        for (int[] prerequisite : prerequisites) {
            int course = prerequisite[0];
            int dependency = prerequisite[1];
            adjacencyList.get(dependency).add(course);
        }

        int[] indegree = new int[numCourses];
        for (int[] prerequisite : prerequisites) {
            indegree[prerequisite[0]]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0)
                q.add(i);
        }
        int nodeCount = 0;
        int[] topsort = new int[numCourses];
        while (!q.isEmpty()) {
            int popped = q.remove();
            topsort[nodeCount] = popped;
            nodeCount++;
            for (int v : adjacencyList.get(popped)) {
                indegree[v]--;
                if (indegree[v] == 0)
                    q.add(v);
            }
        }

        if (nodeCount < numCourses)
            return new int[] {};
        return topsort;
    }
}