class TimeMap {

	Map<String,TreeMap<Integer,String>> tmap;
    public TimeMap() {
        tmap = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        tmap.computeIfAbsent(key, k -> new TreeMap<>())
            .put(timestamp, value);
    }
    
    public String get(String key, int timestamp) {
        if(!tmap.containsKey(key)){
        	return "";
        }
        TreeMap<Integer, String> keyMap = tmap.get(key);
        
        // FIX 2: Use the O(log N) floorKey method.
        // The problem requires the largest timestamp <= the input timestamp.
        // floorKey() does exactly this, efficiently.
        Integer floorKey = keyMap.floorKey(timestamp);
        
        if (floorKey == null) {
            // No timestamp exists that is less than or equal to the input.
            return "";
        }
        
        // Return the value associated with the largest qualifying timestamp.
        return keyMap.get(floorKey);
    }
}
