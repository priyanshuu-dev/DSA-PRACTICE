class Solution {
    public int height(TreeNode root){

        if(root == null){
            return 0;
        }

        int lefth = height(root.left);
        int righth = height(root.right);

        return 1 + Math.max(lefth,righth);
    }

    public int diameterOfBinaryTree(TreeNode root) {

        if(root == null){
            return 0;
        }

        int l = diameterOfBinaryTree(root.left);
        int r = diameterOfBinaryTree(root.right);

        int curr = height(root.left) + height(root.right);

        return Math.max(l,Math.max(r,curr));
    }
}