package treeTraversal;

import java.util.ArrayList;
import java.util.List;

public class BinaryTreePostorderTraversal {

    public List<Integer> postorderTraversal(TreeNode root) {
           
        List<Integer> ls = new ArrayList<>();
        postorder(root, ls);
        return ls;
    }
    private void postorder(TreeNode root, List<Integer> l){
        if(root == null){
            return;
        }
        postorder(root.left, l);
        postorder(root.right, l);
        l.add(root.val);
    }
}
