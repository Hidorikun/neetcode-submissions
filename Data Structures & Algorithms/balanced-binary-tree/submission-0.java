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
    public boolean isBalanced(TreeNode root) {
        boolean[] balanced = new boolean[1];
        balanced[0] = true;
        dfs(root, balanced);
        return balanced[0];
    }

    private int dfs(TreeNode root, boolean[] balanced) {
        if (root == null) {
            return 0;
        }

        int heightLeft = dfs(root.left, balanced);
        int heightRight = dfs(root.right, balanced);

        if (Math.abs(heightLeft - heightRight) > 1) {
            balanced[0] = false;
        }

        return Math.max(heightLeft, heightRight) + 1;
    }
}
