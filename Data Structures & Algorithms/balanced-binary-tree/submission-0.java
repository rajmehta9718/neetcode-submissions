class Solution {
    boolean isBalanced = true;
    public boolean isBalanced(TreeNode root) {
      findBalance(root);
      return isBalanced; 
    }

    public int findBalance(TreeNode root){
        if(root==null){
        	return 0;
        }

        int lh = findBalance(root.left);
        int rh = findBalance(root.right);
        if(Math.abs(lh-rh) > 1){
        	isBalanced = false;
        }

        return 1 + Math.max(lh,rh);
    }
}
