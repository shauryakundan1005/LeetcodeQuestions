/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    boolean res = false;
    public void func(TreeNode root, int sum, int target){
        if(root == null){
            return;
        }
         sum = sum + root.val;
        if(root.left == null && root.right == null){
            if(sum == target){
                res = true;
            }
        }
        func(root.left, sum, target);
        func(root.right, sum, target);
    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root == null){
            return false;
        }
        func(root, 0, targetSum);
        return this.res;
    }
}