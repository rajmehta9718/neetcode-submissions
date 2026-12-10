class Solution {

    public void islandsAndTreasure(int[][] rooms) {
        Queue<int[]> queue = new LinkedList<>();

        for (int i = 0; i < rooms.length; i++) {
            for (int j = 0; j < rooms[0].length; j++) {
                if (rooms[i][j] == 0) {
                    queue.add(new int[] { i, j });
                }
            }
        }
        int[][] directions = { { -1, 0 }, { 0, 1 }, { 1, 0 }, { 0, -1 } };
        while (!queue.isEmpty()) {
            int[] popped = queue.poll();
            int poppedx = popped[0];
            int poppedy = popped[1];
            for (int[] dir : directions) {
                int newx = poppedx + dir[0];
                int newy = poppedy + dir[1];

                if (newx < 0 || newy < 0 || newx >= rooms.length || newy >= rooms[0].length || rooms[newx][newy] == -1 || rooms[newx][newy]<=rooms[poppedx][poppedy])
                    continue;
                rooms[newx][newy] = rooms[poppedx][poppedy] + 1;
                queue.add(new int[] { newx, newy });
            }

        }
    }

}
