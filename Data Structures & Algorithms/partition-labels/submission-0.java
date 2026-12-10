class Solution {
    public List<Integer> partitionLabels(String s) {
        int i = 0, j = 0;
        List<Integer> res = new ArrayList<>();

        while(i<s.length()){

            j = i;
            int k = j+1;
            while(k<s.length()){
                if(s.substring(i,j+1).indexOf(s.charAt(k))==-1){
                    k++;
                }else{
                    j = k;
                    k++;
                }
            }

            res.add(j-i+1);
            i = j+1;
        }
        return res;
    }
}
