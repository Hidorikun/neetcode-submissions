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
        //compute min max values
        Map<TreeNode, Integer> maxs = new HashMap<>();
        Map<TreeNode, Integer> mins = new HashMap<>();

        computeMax(root, maxs);
        computeMin(root, mins);

        // go through and check
        return isBST(root, maxs, mins);
    }

    private boolean isBST(TreeNode node, Map<TreeNode, Integer> maxs, Map<TreeNode, Integer> mins) {
        if (node == null) {
            return true;
        }

        return maxs.get(node.left) < node.val
            && node.val < mins.get(node.right)
            && isBST(node.left, maxs, mins)
            && isBST(node.right, maxs, mins);
    }

    private Integer computeMax(TreeNode node, Map<TreeNode, Integer> maxs) {
        if (node == null) {
            maxs.put(null, -Integer.MAX_VALUE);
            return -Integer.MAX_VALUE;
        }

        Integer max = Math.max(node.val, Math.max(computeMax(node.left, maxs), computeMax(node.right, maxs)));
        maxs.put(node, max);
        return max;
    }

    private Integer computeMin(TreeNode node, Map<TreeNode, Integer> mins) {
        if (node == null) {
            mins.put(null, Integer.MAX_VALUE);
            return Integer.MAX_VALUE;
        }

        Integer min = Math.min(node.val, Math.min(computeMin(node.left, mins), computeMin(node.right, mins)));
        mins.put(node, min);
        return min;
    }
}
