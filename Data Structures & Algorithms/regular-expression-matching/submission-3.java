class Solution {
    public boolean isMatch(String s, String p) {
        int m = s.length(), n = p.length();
        boolean[][] dp = new boolean[m + 1][n + 1];   // dp[i][j] = does s from i match p from j?

        dp[m][n] = true;                              // both used up = match

        // s is used up: the rest of p must be all "x*" pairs
        for (int j = n - 2; j >= 0; j--) {
            dp[m][j] = p.charAt(j + 1) == '*' && dp[m][j + 2];
        }

        for (int i = m - 1; i >= 0; i--) {            // backwards, so row i+1 is ready
            for (int j = n - 1; j >= 0; j--) {        // backwards, so j+1 and j+2 are ready
                boolean match = s.charAt(i) == p.charAt(j) || p.charAt(j) == '.';

                if (j + 1 < n && p.charAt(j + 1) == '*') {
                    boolean zero = dp[i][j + 2];            // skip "x*"
                    boolean many = match && dp[i + 1][j];   // use one char, stay on "x*"
                    dp[i][j] = zero || many;
                } else {
                    dp[i][j] = match && dp[i + 1][j + 1];   // match one char, move both
                }
            }
        }
        return dp[0][0];                              // full s vs full p
    }
}