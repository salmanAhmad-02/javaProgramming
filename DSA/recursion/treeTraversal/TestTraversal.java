package treeTraversal;

public class TestTraversal {
    public static void main(String[] args) {
        
        TreeNode root = new TreeNode(10);

        root.left = new TreeNode(20);
        root.right = new TreeNode(30);

        root.left.left = new TreeNode(40);
        root.left.right = new TreeNode(50);

        root.right.left = new TreeNode(60);
        root.right.right = new TreeNode(70);


        //Inorder Traversal
        BinaryTreeInorderTraversal itrvsl = new BinaryTreeInorderTraversal();
        System.out.println(itrvsl.inorderTraversal(root));

        //Preorder Traversal
        BinaryTreePreorderTraversal ptrvsl = new BinaryTreePreorderTraversal();
        System.out.println(ptrvsl.preorderTraversal(root));

        //Postorder Traversal
        BinaryTreePostorderTraversal pstrvsl = new BinaryTreePostorderTraversal();
        System.out.println(pstrvsl.postorderTraversal(root));
    }
}
