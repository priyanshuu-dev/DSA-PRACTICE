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
     ArrayList<Integer> arr = new ArrayList<>();
    public boolean findTarget(TreeNode root, int k) {
        fn(root,arr);
        int r = arr.size()-1;
        int l = 0;
        while(l<r){
            int sum = arr.get(l)+arr.get(r);
            if(sum==k){
                return true;
            }
            else if(sum>k){
                r-=1;
            }else{
                l+=1;
            }
            
        }
        return false;
       
        
    }
    void fn(TreeNode root,ArrayList<Integer> arr){
        if(root == null){
            return;
        }
        fn(root.left,arr);
        arr.add(root.val);
        fn(root.right,arr);
    }
}