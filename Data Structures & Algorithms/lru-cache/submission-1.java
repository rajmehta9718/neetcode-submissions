class LRUCache {

    class Node{
        Node next;
        Node prev;
        int key;
        int val;
        Node(int key,int val){
            this.key= key;
            this.val = val;
        }
    }

    private int capacity;
    Map<Integer,Node> map;
    Node head;
    Node tail;
    public LRUCache(int capacity) {
        map = new HashMap<>();
        head = new Node(-1,-1);
        tail = new Node(-1,-1);
        head.next = tail;
        tail.prev = head;
        this.capacity = capacity;
    }
    
    public void deleteNode(Node node){
        Node nextNode = node.next;
        Node prevNode = node.prev;
        prevNode.next = nextNode;
        nextNode.prev = prevNode;
    }

    public void insertAtStart(Node node){
        Node nextNode = head.next;
        head.next = node;
        node.prev = head;
        nextNode.prev = node;
        node.next = nextNode;
    }

    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }

        Node node = map.get(key);
        int res = node.val;
        deleteNode(node);
        insertAtStart(node);
        return res;
    }
    
    public void put(int key, int value) {
        Node node = null;
        if(map.containsKey(key)){
            node = map.get(key);   
            node.val = value;
            deleteNode(node);
            insertAtStart(node);         
        }else{
            if(map.size()==capacity){
            Node endNode = tail.prev;
            int toDel = endNode.key;
            map.remove(toDel);
            deleteNode(endNode);
        }
            node = new Node(key,value);
            map.put(key,node);
            insertAtStart(node);
        }
    }
}
