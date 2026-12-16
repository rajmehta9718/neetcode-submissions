class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;

        
        if(digits[n-1]<9){
            digits[n-1]++;
            return digits;
        }

        boolean allNine = true;
        for(int i : digits){
            if(i!=9){
                allNine = false;
                break;
            }
        }

        if(!allNine){
            for(int i = digits.length-1; i>=0; i--){
                if(digits[i]==9){
                    digits[i] = 0;
                }else{
                    digits[i]++;
                    break;
                }
            }
            return digits;
        }

        int[] res = new int[digits.length+1];

        res[0] = 1;
        return res;
    }
}
