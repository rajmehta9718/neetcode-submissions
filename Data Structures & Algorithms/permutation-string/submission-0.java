class Solution {
    boolean contains = false;

    public boolean checkInclusion(String s1, String s2) {
        boolean[] visited = new boolean[s1.length()];
        solve(s1, s2, new StringBuilder(), visited);
        return contains;
    }

    public void solve(String s1, String s2, StringBuilder sb, boolean[] visited){
        if (contains) return;
        if (sb.length() == s1.length()) {
            if (s2.contains(sb.toString())) {
                contains = true;
            }
            return;
        }

        for (int i = 0; i < s1.length(); i++) {
            if (!visited[i]) {
                visited[i] = true;
                sb.append(s1.charAt(i));
                solve(s1, s2, sb, visited);
                sb.deleteCharAt(sb.length() - 1);
                visited[i] = false;
            }
        }
    }
}
