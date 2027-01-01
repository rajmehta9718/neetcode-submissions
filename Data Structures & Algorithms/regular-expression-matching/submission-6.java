class Solution {
    public boolean isMatch(String s, String p) {
        int m = s.length(), n = p.length();
        boolean[] temp = new boolean[n + 1];

        temp[n] = true;                             

        for (int j = n - 2; j >= 0; j--) {
            temp[j] = p.charAt(j + 1) == '*' && temp[j + 2];
        }

        for (int i = m - 1; i >= 0; i--) {
            boolean[] dp = new boolean[n + 1];
            for (int j = n - 1; j >= 0; j--) {   
                boolean match = s.charAt(i) == p.charAt(j) || p.charAt(j) == '.';

                if (j + 1 < n && p.charAt(j + 1) == '*') {
                    boolean zero = dp[j + 2];
                    boolean many = match && temp[j];
                    dp[j] = zero || many;
                } else {
                    dp[j] = match && temp[j + 1];
                }
            }
            temp = dp;
        }
        return temp[0];                             
    }
}