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
	boolean valid = true;
	int prev = Integer.MIN_VALUE;
    public boolean isValidBST(TreeNode root) {
    	isValid(root);    
    	return valid;
    }

    public void isValid(TreeNode root){
    	if(root==null){
    		return;
    	}

    	isValid(root.left);
    	if(root.val <= prev){
    		valid = false;
    		return;
    	}else{
    		prev = root.val;
    	}
    	isValid(root.right);
    } 
}
