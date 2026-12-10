class Solution {
    public int numDecodings(String s) {
       int count = 0;
       int[] map = new int[27];
       Arrays.fill(map,1);
       map[0]=0;
       return solve(0, map, s); 
    }

    public int solve(int idx, int[] map, String s){
        if(idx==s.length()){
            return 1;
        }

        int count = 0;

        for(int i = idx; i < s.length(); i++){
            String sub = s.substring(idx,i+1);
            int num = Integer.parseInt(sub);
            if(num == 0 || num>26){
                break;
            }
            if(map[num]==1){
               count+= solve(i+1,map,s);
            }

        }
        return count;
    }

}
