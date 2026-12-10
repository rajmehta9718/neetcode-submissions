class Solution {
    public int[] countBits(int n) {
        int[] output = new int[n+1];
        if(n==0)return new int[]{0};
        if(n==1)return new int[]{0,1};
        output[0]=0;
        output[1]=1;
        for(int i = 2; i <= n; i++){
            if(i%2==0)output[i]=output[i/2];
            else output[i]=output[i-1]+1;
        }
        return output;
    }
}