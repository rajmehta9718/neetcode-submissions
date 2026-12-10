/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

public class Codec {

    public String serialize(TreeNode root) {
        if(root==null){
            return "";
        }
        StringBuilder list = new StringBuilder();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root); 
        while(!queue.isEmpty()){
        TreeNode popped = queue.poll();
        if(popped==null){
            list.append("null,");
            continue;
        }
        list.append(popped.val).append(",");
        queue.add(popped.left);
        queue.add(popped.right);
        
        }

        return list.toString();
    }

    public TreeNode deserialize(String data) {
       if(data.length()==0 || data==null){
        return null;
       }
        String[] str = data.split(",");
        TreeNode newNode = new TreeNode(Integer.parseInt(str[0]));
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(newNode);
        int i = 1;
        while(!queue.isEmpty()){
        TreeNode popped = queue.poll();
        if(!str[i].equals("null")){
            popped.left = new TreeNode(Integer.parseInt(str[i]));
            queue.add(popped.left);
        }
        i++;
        if(!str[i].equals("null")){
            popped.right = new TreeNode(Integer.parseInt(str[i]));
            queue.add(popped.right);
        }
        i++;
        }

        return newNode;
    }
}

