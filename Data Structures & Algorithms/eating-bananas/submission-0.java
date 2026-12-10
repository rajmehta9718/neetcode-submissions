class Solution {

    public long calculateHours(int[] piles, int k) {
        long totalHours = 0;
        for (int pile : piles) {
            totalHours += (long)(pile + k - 1) / k;
        }
        return totalHours;
    }

    public int minEatingSpeed(int[] piles, int h) {
        Arrays.sort(piles);
        int i = 1, j = piles[piles.length - 1];
        int minBananas = Integer.MAX_VALUE;
        long totalHours = 0;
        while (i <= j) {
            int mid = i + (j - i) / 2;
            totalHours = calculateHours(piles, mid);
            
            if (totalHours > h)
                i = mid + 1;
            else {
                minBananas = Math.min(mid, minBananas);
                j = mid - 1;
            }
        }
        return (int)minBananas;
    }
}