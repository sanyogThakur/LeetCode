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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        int currSum = 0;
        List<List<Integer>> Mainlist = new ArrayList<>();

        return helper(root, targetSum, currSum, Mainlist, new ArrayList<>());
    }

    public List<List<Integer>> helper(TreeNode Node, int targetSum, int currSum, List<List<Integer>> Mainlist, List<Integer> list){
        if(Node == null){
            return Mainlist;
        }

        list.add(Node.val);
        currSum += Node.val;

        if(Node.left == null && Node.right == null){
            if(targetSum == currSum){
                Mainlist.add(new ArrayList<>(list));
            }
            currSum -= Node.val;
            list.remove(list.size()-1);
            return Mainlist;
        }

        helper(Node.left, targetSum, currSum, Mainlist, list);
        helper(Node.right, targetSum, currSum, Mainlist, list);

        currSum -= Node.val;
        list.remove(list.size()-1);
        return Mainlist;
    }
}