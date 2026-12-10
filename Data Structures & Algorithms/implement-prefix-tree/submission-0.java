class PrefixTree {

    class Trie{
        Trie[] children;
        boolean isendofword;
        public Trie(){
            children = new Trie[26];
            isendofword = false;
        }
    }

    Trie root;
    public PrefixTree() {
         root = new Trie();
    }

    public void insert(String word) {
        Trie crawler = root;
        for(char ch : word.toCharArray()){
            if(crawler.children[ch-'a']==null){
                crawler.children[ch-'a']=new Trie();
            }
            crawler = crawler.children[ch-'a'];
        }
        crawler.isendofword = true;
    }

    public boolean search(String word) {
        Trie crawler = root;
        for(char ch : word.toCharArray()){
            if(crawler.children[ch-'a']==null){
                return false;
            }
            crawler = crawler.children[ch-'a'];
        }
        return crawler.isendofword;
    }

    public boolean startsWith(String word) {
        Trie crawler = root;
        for(char ch : word.toCharArray()){
            if(crawler.children[ch-'a']==null){
                return false;
            }
            crawler = crawler.children[ch-'a'];
        }
        return true;
    }
}
