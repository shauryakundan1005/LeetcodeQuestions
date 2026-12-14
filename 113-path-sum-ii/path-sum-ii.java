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
    List<Integer> list = new ArrayList<>();
    List<List<Integer>> ans = new ArrayList<>();
    public void func(TreeNode root, int sum, int target){
        if(root == null){
            return;
        }
        sum = sum + root.val;
        list.add(root.val);
        if(root.left == null && root.right == null){
            if(sum == target){
                ans.add(new ArrayList<>(list));
            }
        }
        func(root.left, sum, target);
        func(root.right, sum, target);
        list.remove(list.size() - 1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        if(root == null){
            return ans;
        }
        func(root, 0, targetSum);
        return ans;
    }
}