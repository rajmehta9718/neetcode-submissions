class Solution {
    public boolean isHappy(int n) {
        int i = n;
        Set<Integer> set = new HashSet<>();
        set.add(i);
        while(i!=1){
            int newNumber = 0;
            while(i > 0){
                newNumber += (int)Math.pow(i%10,2);
                i/=10;
            }
            i = newNumber;
            if(!set.contains(i)){
                set.add(i);
            }else return false;
        }

        return true;
    }
}
