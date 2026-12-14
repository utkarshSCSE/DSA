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
    private TreeNode previousNode;
    private TreeNode firstSwappedNode;
    private TreeNode secondSwappedNode;

    public void recoverTree(TreeNode root) {
        inOrderTraversal(root);

        int temp = firstSwappedNode.val;
        firstSwappedNode.val = secondSwappedNode.val;
        secondSwappedNode.val = temp;
    }

    private void inOrderTraversal(TreeNode currentNode) {
        if (currentNode == null) {
            return;
        }

        inOrderTraversal(currentNode.left);

        if (previousNode != null && previousNode.val > currentNode.val) {
            if (firstSwappedNode == null) {
                firstSwappedNode = previousNode;
            }
            secondSwappedNode = currentNode;
        }

        previousNode = currentNode;

        inOrderTraversal(currentNode.right);
    }
}