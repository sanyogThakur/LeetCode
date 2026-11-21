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
    
    int diameter = 0;

    public int Calculate_Diameter(TreeNode root){
        if(root == null){
            return 0;
        }

        //Left Height
        int left = Calculate_Diameter(root.left);

        //Right Height
        int right = Calculate_Diameter(root.right);

        /*current Node Diameter Calculate, Observe Question Never Ask Whether Diameter Pass From Left Subtree
        Or Right Subtree we dont have to maintain Left & Right Subtree Biggest Diameter Calculation and root Diameter Calculation, Then Want Biggest Diameter from anywhere from Tree That's We Make Local Variable
        (diameter)*/
        diameter = Math.max(diameter, (left+right));

        return Math.max(left, right)+1;
    }

    public int diameterOfBinaryTree(TreeNode root) {
        Calculate_Diameter(root);
        return diameter;
    }
}