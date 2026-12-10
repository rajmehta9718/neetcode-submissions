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
    public int maxPathSum(TreeNode root) {
        if(root==null){
            return 0;
        }
        long[] res = new long[1];
        res[0] = Integer.MIN_VALUE;
        maxPath(root,res);
        return (int)res[0];
    }

    public long maxPath(TreeNode root,long[] res){
        if(root == null){
            return 0;
        }
        long leftSum = maxPath(root.left,res);
        long rightSum = maxPath(root.right,res);
        res[0] = Math.max(res[0],leftSum + root.val + rightSum);
        return root.val + Math.max(leftSum,rightSum) < 0 ? 0 : Math.max(leftSum,rightSum)+root.val;
    }
}
