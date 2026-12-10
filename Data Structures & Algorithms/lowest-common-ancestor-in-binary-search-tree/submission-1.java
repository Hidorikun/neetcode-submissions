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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode curr = root; 

        while (curr != null) {
            if (p.val < curr.val && q.val < curr.val) {
                curr = curr.left; // when both are left, go left
            } else if (curr.val < p.val && curr.val < q.val) {
                curr = curr.right; // when both are right, go right
            } else {
                return curr; //when one is left and one is right, this is LCA
            }
        }

        return null;
    }

}
