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
    public int sumNumbers(TreeNode root) {
        int value = 0;
        return helper(root, value);
    }

    public int helper(TreeNode root, int value){
        if(root == null){
            return value;
        }

        int current = value == 0 ? root.val : (value*10) + root.val;

        int left = helper(root.left, current);
        int right = helper(root.right, current);

        if((root.left == null && root.right == null) || right == current){
            return left;
        }else if(left == current){
            return right;
        }

        return left + right;
    }
}