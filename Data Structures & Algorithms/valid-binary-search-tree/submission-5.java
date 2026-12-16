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
    public boolean isValidBST(TreeNode root) {
        Integer inf = Integer.MAX_VALUE;
        return isValidBST(root, -inf, inf);
    }

    private boolean isValidBST(TreeNode node, Integer left, Integer right) {
        if (node == null) {
            return true;
        }

        return (left < node.val && node.val < right)
            && isValidBST(node.left, left, node.val)
            && isValidBST(node.right, node.val, right);
    }
}
