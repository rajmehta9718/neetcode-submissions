class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        generate(0,0,n,new StringBuilder(),res);
        return res;
    }

    public void generate(int openCount, int closeCount, int n, StringBuilder sb, List<String> res){
        if(openCount>n || closeCount>openCount)return;
        if(sb.length()==2*n && openCount==closeCount){
            res.add(sb.toString());
        }
        sb.append('(');
        generate(openCount+1, closeCount, n, sb, res);
        sb.deleteCharAt(sb.length()-1);
        sb.append(')');
        generate(openCount, closeCount+1, n, sb, res);
        sb.deleteCharAt(sb.length()-1);
    }
}
