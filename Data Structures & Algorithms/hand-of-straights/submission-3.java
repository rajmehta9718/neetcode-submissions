class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length % groupSize != 0){
            return false;
        }
        Map<Integer,Integer> map = new HashMap<>();

        for(int i : hand){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        Arrays.sort(hand);
        for(int i : hand){
            if(map.get(i)>0){
                for(int num = i; num < i+groupSize; num++){
                    if(map.getOrDefault(num,0)==0){
                        return false;
                    }
                    map.put(num,map.get(num)-1);
                }
            }
        }

        return true;
    }
}


