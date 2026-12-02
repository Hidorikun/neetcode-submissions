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
    public int diameterOfBinaryTree(TreeNode root) {
        Map<TreeNode, Integer> depthByNode = new HashMap<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int max = 0;

        computeDepths(root, depthByNode);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            
            if (node != null) {
                queue.add(node.left);
                queue.add(node.right);

                int diameter = depthByNode.get(node.left) + depthByNode.get(node.right);
                max = Math.max(max, diameter);
            }
        }

        return max;
    }

    private int computeDepths(TreeNode root, Map<TreeNode, Integer> depthByNode) {
        if (root == null) {
            depthByNode.put(null, 0);
            return 0;
        }

        int depth = 1 + Math.max(
            computeDepths(root.left, depthByNode), 
            computeDepths(root.right, depthByNode)
        );

        depthByNode.put(root, depth);

        return depth;
    }

}
