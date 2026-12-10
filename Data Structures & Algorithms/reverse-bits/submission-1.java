class Solution {
    public int reverseBits(int n) {
        int res = 0;
        for(int i = 0; i <= 31; i++){
            int mybit = n >> i & 1;
            res |= mybit << (31-i); 
        }
        return res;
    }
}
