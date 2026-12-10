class Pair{
    String word;
    int len;
    public Pair(String word, int len){
        this.word=word;
        this.len=len;
    }
}
class Solution {
    
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
      if(!wordList.contains(endWord))return 0;
      Set<String> set = new HashSet<>();
      for(String s : wordList)set.add(s);
      Queue<Pair> queue = new LinkedList<>();
      queue.add(new Pair(beginWord,1));

      while(!queue.isEmpty()){
        Pair popped = queue.poll();
        String prev = popped.word;
        int len = popped.len;
        char[] prevArr = prev.toCharArray();
        if(prev.equals(endWord))return len;
        for(int i = 0; i < prev.length(); i++){
            char original = prevArr[i];
            for(char c = 'a'; c <= 'z'; c++){
                prevArr[i] = c;
                String newStr = new String(prevArr);
                if(set.contains(newStr)){
                    queue.add(new Pair(newStr, len+1));
                    set.remove(newStr);
                }
            }
            prevArr[i]=original;
        }
      }
      return 0;
    }
}