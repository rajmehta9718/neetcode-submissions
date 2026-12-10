
class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < numCourses; i++){
            adj.add(new ArrayList<>());
        }

        int[] inline = new int[numCourses];

        for(int[] prereq : prerequisites){
            inline[prereq[0]]++;
            adj.get(prereq[1]).add(prereq[0]);
        }   

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < numCourses; i++) {
            if (inline[i] == 0) {
                queue.add(i);
            }
        }

        int count = 0;
        while(!queue.isEmpty()){
            int popped = queue.poll();
            count++;
            for(int v : adj.get(popped)){
                inline[v]--;

                if(inline[v]==0){
                    queue.add(v);
                }
            }
        }

        return count==numCourses;
    }
}
