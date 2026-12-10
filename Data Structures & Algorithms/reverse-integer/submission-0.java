class Solution {
    public int reverse(int x) {
        boolean neg = false;
        if(x<0){
            x= x* (-1);
            neg = true;
        }

        long res = 0;

        
        while(x>0){
            int modu = x%10;
            res = res*10+modu;
            x/=10;
        }
        if(neg)res*=(-1);
        if(res>Integer.MAX_VALUE || res<Integer.MIN_VALUE)return 0;
        return (int)res;
    }
}
