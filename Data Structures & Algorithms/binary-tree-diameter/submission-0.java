class Solution {
	int diameter = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        if(root==null){
        	return 0;
        }

        solve(root);
        return diameter;
    }

    public int solve(TreeNode root){
    	if(root==null){
    		return 0;
    	}

    	int lh = solve(root.left);
    	int rh = solve(root.right);

    	diameter = Math.max(diameter,lh+rh);
    	return 1 + Math.max(lh,rh);
    }
}
