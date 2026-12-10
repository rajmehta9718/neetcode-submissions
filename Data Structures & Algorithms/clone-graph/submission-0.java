/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        
        if (node == null) return null;
        Queue<Node> queue = new LinkedList<>();

        queue.add(node);
        Map<Node,Node> map = new HashMap<>();

        Node newNode = new Node(node.val);

        map.put(node,newNode);
        while(!queue.isEmpty()){
            Node popped = queue.poll();
            Node cloneNode = map.get(popped);
;            for(Node neighbor : popped.neighbors){
                if(!map.containsKey(neighbor)){
                     Node cloneNeighbor = new Node(neighbor.val);
                     map.put(neighbor,cloneNeighbor);
                     queue.add(neighbor);
                }
                cloneNode.neighbors.add(map.get(neighbor));
            }

            map.put(popped,cloneNode);
        }

        return map.get(node);
    }
}