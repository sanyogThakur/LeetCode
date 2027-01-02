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
    public List<Integer> preorderTraversal(TreeNode root) {
        return helper(root, new ArrayList<>());
    }

    public List<Integer> helper(TreeNode Node, List<Integer> list){
        if(Node == null){
            return list;
        }

        list.add(Node.val);
        helper(Node.left, list);
        helper(Node.right, list);

        return list;
    }
}