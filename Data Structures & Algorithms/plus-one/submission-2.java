class Solution {
    public int[] plusOne(int[] digits) {
        if(digits[digits.length-1]!=9){
            digits[digits.length-1]++;
            return digits;
        }
        long num = 0;
        for(int i : digits){
            num = (num*10)+i;
        }

        num+=1;
        List<Integer> list = new ArrayList<>();
        while(num>0){
            list.add((int)num%10);
            num/=10;
        }

        int[] res = new int[list.size()];
        int index = 0;
        for(int x = list.size()-1; x>=0; x--){
            res[index++]=list.get(x);
        }
        return res;

    }
}
