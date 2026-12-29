class Solution {
    int ans = Integer.MAX_VALUE;
    TreeNode prev = null;

    public int minDiffInBST(TreeNode root) {
        in(root);
        return ans;
    }

    void in(TreeNode root) {
        if (root == null) return;

        in(root.left);

        if (prev != null)
            ans = Math.min(ans, root.val - prev.val);

        prev = root;

        in(root.right);
    }
}