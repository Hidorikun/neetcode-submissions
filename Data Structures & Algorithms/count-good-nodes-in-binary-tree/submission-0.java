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
    public int goodNodes(TreeNode root) {
        return dfs(root, -Integer.MAX_VALUE);
    }

    private int dfs(TreeNode node, int max) {
        if (node == null) { 
            return 0;
        }

        int newMax = Math.max(node.val, max);
        int point = node.val >= max ? 1 : 0;

        return point + 
            dfs(node.left, newMax) + 
            dfs(node.right, newMax);
    }
}
