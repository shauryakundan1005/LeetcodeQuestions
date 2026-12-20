
class Solution {
    TreeNode prev = null;
    TreeNode first = null;
    TreeNode second = null;

    public void func(TreeNode root) {
        if (root == null) {
            return;
        }

        func(root.left);

        if (prev != null && prev.val > root.val) {

            if (first == null) {
                first = prev;
            }

            second = root;
        }

        prev = root;

        func(root.right);
    }

    public void recoverTree(TreeNode root) {
        func(root);

        int temp = first.val;
        first.val = second.val;
        second.val = temp;
    }
}
