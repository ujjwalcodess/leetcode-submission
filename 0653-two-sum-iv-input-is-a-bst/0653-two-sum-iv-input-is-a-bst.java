class Solution {
    public boolean findTarget(TreeNode root, int k) {
        boolean a = in(root, k, root);
        return a;
    }

    boolean in(TreeNode root, int k, TreeNode prev) {
        if (root == null)
            return false;

        if (search(prev, k - root.val, root))
            return true;

        return in(root.left, k, prev) || in(root.right, k, prev);
    }

    boolean search(TreeNode root, int k, TreeNode prev) {
        if (root == null)
            return false;

        if (root.val == k && root != prev)
            return true;

        return search(root.left, k, prev) || search(root.right, k, prev);
    }
}