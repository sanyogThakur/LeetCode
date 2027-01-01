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
class Solution{
    public int minCount = Integer.MAX_VALUE;
    public int minDepth(TreeNode root){
        if(root == null){
            return 0;
        }

        helper(root, 0);
        int Ans = minCount;
        minCount = Integer.MAX_VALUE;
        
        return Ans;
    }

    public void helper(TreeNode root, int currCount){
        if(root.left == null && root.right == null){
            minCount = Math.min(currCount+1, minCount);
            return;
        }

        if(root.left != null){
            helper(root.left, currCount+1);
        }

        if(root.right != null){
            helper(root.right, currCount+1);
        }

        return;
    }
}