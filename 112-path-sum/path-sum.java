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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        int currentSum = 0;
        return helper(root, targetSum, currentSum);
    }

    public boolean helper(TreeNode root, int targetSum, int currentSum){
        if(root == null){
            return false;
        }

        currentSum += root.val;

        if(root.left == null && root.right == null){
            if(currentSum == targetSum){
                return true;
            }
            return false;
        }

        boolean left = helper(root.left, targetSum, currentSum);
        boolean right = helper(root.right, targetSum, currentSum);

        return left != false ? left : right;
    }
}