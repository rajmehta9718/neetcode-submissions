class Solution {
    public String minWindow(String s, String t) {
        int[] buffer = new int[256];
        int minSize = Integer.MAX_VALUE;
        for (char ch : t.toCharArray())
            buffer[ch]++;
        int start = -1;
        int i = 0, j = 0, count = 0, m = t.length();
        while (j < s.length()) {
            if (buffer[s.charAt(j)] > 0) {
                count++;
            }
            buffer[s.charAt(j)]--;
            while (count == m) {
                if ((j - i + 1) < minSize) {
                    start = i;
                    minSize = j - i + 1;
                }
                buffer[s.charAt(i)]++;
                if (buffer[s.charAt(i)] > 0)
                    count--;
                i++;
            }
            j++;
        }

        return start == -1 ? "" : s.substring(start, start + minSize);
    }
}