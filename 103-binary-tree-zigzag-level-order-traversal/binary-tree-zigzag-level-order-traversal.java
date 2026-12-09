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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        Queue<TreeNode> q = new ArrayDeque<>();
        List<List<Integer>> res = new ArrayList<>();
        if(root == null){
            return res;
        }
        q.offer(root);
        int pattern = 1;
        while(!q.isEmpty()){
            int levelSize = q.size();
            List<Integer> tmp = new ArrayList<>();
            while(levelSize-->0){
                TreeNode node = q.poll();
                tmp.add(node.val);
        
                    if(node.left != null){
                        q.offer(node.left);
                    }
                    if(node.right != null){
                        q.offer(node.right);
                    }
               
                
            }
            if(pattern == 0){
                Collections.reverse(tmp);
               }
            res.add(tmp);
            pattern = 1 - pattern;

        }
        return res;
    }
}