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

	int count = 0;
    public int goodNodes(TreeNode root) {
        if(root==null){
        	return 0;
        }
        solve(root,Integer.MIN_VALUE);
        return count;

    }

    private void solve(TreeNode root, int prevmax){
    	if(root==null){
    		return;
    	}

    	if(root.val >= prevmax){
    		prevmax = root.val;
    		count++;
    	}

    	solve(root.left,prevmax);
    	solve(root.right,prevmax);
    }
}
