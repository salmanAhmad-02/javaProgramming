package treeTraversal;

import java.util.LinkedList;
import java.util.List;

public class BinaryTreePreorderTraversal {
    public List<Integer> preorderTraversal(TreeNode root){
        List<Integer> ls = new LinkedList<>();
        preorder(root, ls);
        return ls;
    }
    private void preorder(TreeNode root, List<Integer> l){
        if(root == null){
            return;
        }
        l.add(root.val);
        preorder(root.left, l);
        preorder(root.right, l);
    }
}
