class Solution {
    class Trie{
        Trie[] children;
        String word;
        public Trie(){
            children = new Trie[26];
            word = null;
        }
    }
    private Trie root;
    public Solution(){
        root = new Trie();
    }
    public List<String> findWords(char[][] board, String[] words) {
       for(String word : words){
        insert(word);
       }
       List<String> res = new ArrayList<>();
       for(int i = 0; i < board.length; i++){
        for(int j = 0; j < board[0].length; j++){
            if(root.children[board[i][j]-'a']!=null){
                Trie crawler = root;
                search(i,j,crawler,res,board);
            }
        }
       }

       return res; 
    }

    private void search(int i, int j, Trie root, List<String> res,char[][] board){
        if(i<0 || j<0 || i>=board.length || j>=board[0].length || board[i][j]=='#' || root.children[board[i][j]-'a']==null){
            return;
        }
        root = root.children[board[i][j]-'a'];
        if(root.word!=null){
            res.add(root.word);
            root.word=null;
        }
        char ch = board[i][j];
        board[i][j]='#';
        search(i+1,j,root,res,board);
        search(i,j+1,root,res,board);
        search(i-1,j,root,res,board);
        search(i,j-1,root,res,board);
        board[i][j]=ch;
    }

    public void insert(String word) {
        Trie crawler = root;
        for(char ch : word.toCharArray()){
            if(crawler.children[ch-'a']==null){
                crawler.children[ch-'a']=new Trie();
            }
            crawler = crawler.children[ch-'a'];
        }
        crawler.word = word;
    }
}
