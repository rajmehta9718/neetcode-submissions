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

class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        if(root == null){
        	return new ArrayList<>();
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        List<List<Integer>> res= new ArrayList();
        while(!queue.isEmpty()){
        	int size = queue.size();
        	List<Integer> subres = new ArrayList();

        	for(int i = 0; i < size; i++){
        		TreeNode polled = queue.poll();
        		subres.add(polled.val);
        		if(polled.left!=null){
        			queue.add(polled.left);
        		}
        		if(polled.right!=null){
        			queue.add(polled.right);
        		}
        	}

        	res.add(subres);
        }

        return res;

    }
}
