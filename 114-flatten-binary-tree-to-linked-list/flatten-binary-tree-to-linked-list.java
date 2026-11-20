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
    public TreeNode find(TreeNode node){
        if(node.right == null){
            return node;
        }

        return find(node.right);
    }

    public void flatten(TreeNode root) {
        //Base Case
        if(root == null){
            return;
        }

        if(root.left != null){
            TreeNode rightMost = find(root.left);

            rightMost.right = root.right;
            root.right = root.left;
            root.left = null;
        }

        flatten(root.right);
    }
}