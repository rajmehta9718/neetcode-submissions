class Solution {
    class Pair{
        String word;
        int pos;
        public Pair(String word, int pos){
            this.word = word;
            this.pos = pos;
        }
    }
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if(beginWord.equals(endWord)){
            return 1;
        }
        if(!wordList.contains(endWord)){
            return 0;
        }
        Queue<Pair> queue = new LinkedList<>();
        
        queue.add(new Pair(beginWord,1));

        while(!queue.isEmpty()){
            Pair popped = queue.poll();

            char[] thisword = popped.word.toCharArray();
            int thispos = popped.pos;

            for(int i = 0; i < thisword.length; i++){
                char ch = thisword[i];

                for(char j = 'a'; j <= 'z'; j++){
                    if(j==ch)continue;
                    thisword[i] = j;
                    if(new String(thisword).equals(endWord)){
                        return thispos+1;
                    }
                    if(wordList.contains(new String(thisword))){
                        queue.add(new Pair(new String(thisword),thispos+1));
                        wordList.remove(new String(thisword));
                    } 
                }

                thisword[i] = ch;
            } 

        }

        return 0;
    }
}
