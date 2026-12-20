class CountSquares {
    private int[][] cnt;                            // cnt[x][y] = copies of point (x, y)
    private Set<Integer> unique = new HashSet<>();  // each distinct point once, encoded as x * 1001 + y

    public CountSquares() {                         // constructor name must match the class name
        cnt = new int[1001][1001];
    }

    public void add(int[] point) {
        cnt[point[0]][point[1]]++;                  // count every copy
        unique.add(point[0] * 1001 + point[1]);     // store the point once; a duplicate is ignored
    }

    public int count(int[] point) {
        int x = point[0], y = point[1];
        int total = 0;

        for (int key : unique) {
            int px = key / 1001, py = key % 1001;   // decode back to (px, py)

            if (Math.abs(px - x) != Math.abs(py - y) || px == x) continue;  // not a square diagonal

            total += cnt[px][py] * cnt[x][py] * cnt[px][y];  // diagonal copies × the two other corners
        }
        return total;
    }
}