class TimeMap {
    
    private class Pair{
        int timestamp;
    String value;
        Pair(int timestamp, String value){
            this.timestamp = timestamp;
            this.value = value;
        }
    }

    Map<String,List<Pair>> map;
    public TimeMap() {
        map = new HashMap<>();
    }
    
   public void set(String key, String value, int timestamp) {
    List<Pair> list = map.get(key);
    if (list == null) {
        list = new ArrayList<>();
        map.put(key, list);
    }
    list.add(new Pair(timestamp, value));
}
    
    public String get(String key, int givenTimestamp) {
         List<Pair> list = map.get(key);
         if(list==null)return "";
         int i = 0;
         int j = list.size()-1;
         int mindiff = Integer.MAX_VALUE;
         int diff = 0;
         String res = "";
         while(i<=j){
         int mid = i + (j-i)/2;
         int midTime = list.get(mid).timestamp;
         if(midTime<=givenTimestamp){
            diff = Math.abs(givenTimestamp-midTime);
            if(diff<mindiff){
                res = list.get(mid).value;
                mindiff = diff;
            }
         }
         if(givenTimestamp>midTime)i = mid+1;
         else{
            j = mid-1;
         }
         }
return res;
    }
}


