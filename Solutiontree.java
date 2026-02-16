// Definition for a binary tree node.
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {
    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

public class Solutiontree {

    // Helper method to check if two trees are identical
    public boolean isIdentical(TreeNode root, TreeNode subRoot) {
        if (root == null && subRoot == null) {
            return true;
        }
        if (root == null || subRoot == null) {
            return false;
        }
        if (root.val == subRoot.val) {
            return isIdentical(root.left, subRoot.left) && isIdentical(root.right, subRoot.right);
        }
        return false;
    }

    // Main method to check if subRoot is a subtree of root
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (subRoot == null) {
            return true;
        }
        if (root == null) {
            return false;
        }
        if (isIdentical(root, subRoot)) {
            return true;
        }
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    // You can add a main method here to test the functionality
    public static void main(String[] args) {
        // Example usage:
        TreeNode root = new TreeNode(3,
                            new TreeNode(4,
                                new TreeNode(1),
                                new TreeNode(2)),
                            new TreeNode(5));

        TreeNode subRoot = new TreeNode(4,
                                new TreeNode(1),
                                new TreeNode(2));

        Solutiontree sol = new Solutiontree();
        System.out.println(sol.isSubtree(root, subRoot)); // Output: true
    }
}
