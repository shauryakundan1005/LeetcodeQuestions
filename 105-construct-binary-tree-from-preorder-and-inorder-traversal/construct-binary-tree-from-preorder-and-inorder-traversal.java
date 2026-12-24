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
    int idx = 0;
    HashMap<Integer, Integer> map = new HashMap<>();
    public TreeNode func(int[] preorder, int low, int high){
        if(low>high){
            return null;
        }
        int num = preorder[idx];
        TreeNode node = new TreeNode(preorder[idx]);
        int id = map.get(num);
        idx +=1;
        node.left = func(preorder, low, id-1);
        node.right = func(preorder, id+1, high);
        return node;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i = 0; i < inorder.length; i++){
            map.put(inorder[i], i);
        }
        TreeNode root = func(preorder, 0, inorder.length - 1);
        return root;
    }
}