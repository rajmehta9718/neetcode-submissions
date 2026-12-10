class Solution {
    Set<Integer> set = new HashSet<>();
    public boolean isHappy(int n) {
        
        if(n==1)return true;
        long sumsquares = 0;
        while(n>0){
            int x = n%10;
            sumsquares+=Math.pow(x,2);
            n/=10;
        }
        if(set.contains((int) sumsquares))return false;
        set.add((int)sumsquares);
        return isHappy((int)sumsquares);
    }
}


