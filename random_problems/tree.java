

public class tree {
    
   static class node{ 
    int data;
    node left;
    node right;

    node(int data){
        this.data=data;
        

    }

    }

    static void inorder(node root){
        if(root == null){
            return ;
        }

        inorder(root.left);
        System.out.println(root.data);
        inorder(root.right);
    }
    public static void main(String[] args) {
        node root = new node(1);

        root.left = new node(2);
        root.right = new node(3);

        root.left.left= new node(4);
        root.right.right = new node(5);

        inorder(root);

    }
    
}
   
