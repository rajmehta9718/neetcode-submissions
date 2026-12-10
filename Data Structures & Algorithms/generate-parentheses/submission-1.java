class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();

        solve(n, 0, 0, res, new StringBuilder());
        return res;
    }

    private void solve(int n, int open, int close, List<String> res, StringBuilder sb){
        if(open > n || close > open){
            return;
        }

        if(sb.length() == 2*n){
            res.add(new String(sb));
        }

        sb.append('(');
        solve(n, open+1, close, res, sb);
        sb.deleteCharAt(sb.length()-1);
        sb.append(')');
        solve(n, open, close+1, res, sb);
        sb.deleteCharAt(sb.length()-1);

    }
}
