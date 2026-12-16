class Solution {
    public boolean isHappy(int n) {

        int num = n;
        int newnum = 0, prod = 0;
        boolean[] seen = new boolean[1001];
        seen[n] = true;
        while(true){

            newnum = 0;
            prod = 0;
            while(num>0){
                prod = num%10;
                newnum += (prod*prod);
                num/=10;
            }

            if(newnum==1){
                break;
            }

            if(seen[newnum]){
                return false;
            }
            seen[newnum] = true;
            num = newnum;
        }

        return true;    
    }
}


