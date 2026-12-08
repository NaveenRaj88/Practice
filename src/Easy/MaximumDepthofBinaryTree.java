package Easy;

public class MaximumDepthofBinaryTree {
    static void main() {

    }

    public static int maxDepth(TreeNode root) {
        if(root == null){
            return 0;
        }
        int maxDepth = 1+ Math.max(maxDepth(root.left),  maxDepth(root.right));
        return maxDepth;
    }
}
