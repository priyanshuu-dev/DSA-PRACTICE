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
    
    boolean ans = false;
    public boolean hasPathSum(TreeNode root, int targetSum) {
        fn(root,targetSum,0);
        return ans;
        
    }
    void fn(TreeNode root,int k,int curr){

        if(root == null){
            return;
        }
        curr += root.val;
        if(root.left == null && root.right==null){
            if(curr==k){
                ans=true;
                return;
            }

        }
        fn(root.left,k,curr);
        fn(root.right,k,curr);
    }
}