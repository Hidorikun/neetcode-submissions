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
        Map<TreeNode, TreeNode> parents = new HashMap<>();
        Map<TreeNode, Boolean> visited = new HashMap<>();

        computeParents(root, null, parents);

        TreeNode curr = p;

        while (curr != null) {
            visited.put(curr, true);
            curr = parents.get(curr);
        }

        curr = q;
        while (!visited.containsKey(curr)) {
            curr = parents.get(curr);
        }

        return curr;
    }

    private void computeParents(TreeNode node, TreeNode parent, Map<TreeNode, TreeNode> parents) {
        if (node == null) {
            return;
        }

        parents.put(node, parent);

        computeParents(node.left, node, parents);
        computeParents(node.right, node, parents);
    }


}
