/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    TreeNode ans;

    public int helper(TreeNode root, TreeNode p, TreeNode q){
        if(root == null){
            return 0;
        }
        int self = 0;
        int left = helper(root.left, p, q);
        int right = helper(root.right, p, q);
        if(root.val == p.val || root.val ==q.val){
            self = 1;
        }
        int total = left + right + self;
        if(total == 2 && ans == null){
            ans = root;
        }
        return total;
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null){
            return root;
        }
        int total = helper(root, p, q);
        if(total == 2){
            return ans;
        }
        return root;
    }
}