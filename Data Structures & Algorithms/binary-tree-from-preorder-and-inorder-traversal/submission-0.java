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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> indexOf = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            indexOf.put(inorder[i], i);
        }

        return build(preorder, 0, inorder, 0, inorder.length, indexOf);
    }

    private TreeNode build(int[] preorder, 
                           int pOffset, 
                           int[] inorder, 
                           int iOffset, 
                           int size, 
                           Map<Integer, Integer> indexOf) {
        if (size == 0) {
            return null;
        }

        TreeNode root = new TreeNode(preorder[pOffset]);

        int mid = indexOf.get(root.val);
        int s1 = mid - iOffset;
        int s2 = iOffset + size - mid - 1;
        root.left = build(preorder, pOffset + 1, inorder, iOffset, s1, indexOf);
        root.right = build(preorder, pOffset + 1 + s1, inorder, mid + 1, s2, indexOf);

        return root;
    }
}
