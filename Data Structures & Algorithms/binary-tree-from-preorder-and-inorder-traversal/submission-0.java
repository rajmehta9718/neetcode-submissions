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
    private int idx;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        idx = 0;
 		return build(0,inorder.length-1,preorder,inorder);	
    }

    public TreeNode build(int i, int j, int[] preorder, int[] inorder) {
    	if(i>j){
    		return null;
    	}
        int val = preorder[idx];
    	TreeNode root = new TreeNode(val);
    	int indx = 0;
    	for(int x= i; x<=j; x++){
    		if(inorder[x]==val){
    			indx = x;
    			break;
    		}
    	}
        idx++;
    	root.left = build(i,indx-1,preorder,inorder);
    	root.right = build(indx+1,j,preorder,inorder);
    	return root;
    }
}


   

