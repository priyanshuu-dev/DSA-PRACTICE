/* Structure of a Binary Tree Node
class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int val) {
        data = val;
        left = right = null;
    }
};*/

class Solution {
    int count = 0;
    int ans =0;
    public int kthLargest(Node root, int k) {
      
      fn(root,k);
      return ans;
        
    }
    void fn(Node root,int k){
        if(root == null){
            return ;
        }
        
        fn(root.right,k);
        
        count +=1;
        if(count == k){
            ans = root.data;
        }
        
        fn(root.left,k);
    }
}