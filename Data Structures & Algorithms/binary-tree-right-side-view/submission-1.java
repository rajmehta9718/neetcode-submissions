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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList();
        solve(root,res,new HashSet(),0);
        return res;
    }

    public void solve(TreeNode root, List<Integer> list, Set<Integer> set, int height){
    	if(root==null){
    		return;
    	}

    	if(!set.contains(height)){
    	set.add(height);
    	list.add(root.val);
    	}
    	
    	solve(root.right,list,set,height+1);
    	solve(root.left,list,set,height+1);
    }
}
