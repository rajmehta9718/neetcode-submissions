class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map = new HashMap<>();
        for(String str : strs){
            String beforeSorted = str;
            char[] sortedArray = str.toCharArray();
            Arrays.sort(sortedArray);
            String sorted = new String(sortedArray);
            if(map.containsKey(sorted)){
                List<String> list = map.get(sorted);
                list.add(beforeSorted);
                map.put(sorted,list);
            }
            else{
                List<String> list = new ArrayList<>();
                list.add(beforeSorted);
                map.put(sorted,list);
            }

        }

        List<List<String>> res = new ArrayList<>();
        for(String key : map.keySet()){
            res.add(map.get(key));
        }
        return res;
    }
}
