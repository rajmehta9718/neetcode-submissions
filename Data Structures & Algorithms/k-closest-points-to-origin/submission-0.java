
class Pair {
    int[] point;
    double distance;

    Pair(int[] point, double distance) {
        this.point = point;
        this.distance = distance;
    }
}

class Solution {
    public int[][] kClosest(int[][] points, int k) {

        PriorityQueue<Pair> maxheap = new PriorityQueue<>(
                (p1, p2) -> Double.compare(p2.distance, p1.distance));
        double x2 = 0.0;
        double y2 = 0.0;
        for (int[] point : points) {
            x2 = Math.pow(point[0], 2);
            y2 = Math.pow(point[1], 2);
            double sumSq = x2 + y2;
            double sqt = Math.sqrt(sumSq);
            if (maxheap.size() == k) {
                if (maxheap.peek().distance > sqt) {
                    maxheap.poll();
                    maxheap.add(new Pair(point, sqt));
                }
            } else
                maxheap.add(new Pair(point, sqt));
        }

        int[][] res = new int[k][2];
        int i = 0;
        while (i < k) {
            res[i] = maxheap.poll().point;
            i++;
        }
        return res;
    }
}