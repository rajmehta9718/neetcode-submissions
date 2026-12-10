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
	int kths = 0;
    public int kthSmallest(TreeNode root, int k) {
        solve(root,k);
        return kths;
    }

    public void solve(TreeNode root, int k){
    	if(root==null){
    		return;
    	}

    	solve(root.left,k);
    	count++;
    	if(count==k){
    		kths = root.val;
    		return;
    	}
    	solve(root.right,k);
    }
}
