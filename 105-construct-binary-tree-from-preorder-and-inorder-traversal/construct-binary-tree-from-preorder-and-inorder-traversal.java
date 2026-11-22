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

    // public int findIDX(int[] inorder, int key){
    //     for(int i=0;i<inorder.length;i++){
    //         if(key == inorder[i]){
    //             return i;
    //         }
    //     }
    //     return -1;
    // }

    // int idx = 0;
    // public TreeNode buildTree(int[] preorder, int[] inorder) {
    //     return helper(preorder, inorder, 0, inorder.length-1);
    // }

    // public TreeNode helper(int[] preorder, int[] inorder, int start, int end){
    //     if(idx == preorder.length || start > end){
    //         return null;
    //     }

    //     TreeNode root = new TreeNode(preorder[idx]);
    //     idx++;

    //     int separator = findIDX(inorder, root.val);

    //     root.left = helper(preorder, inorder, start, separator-1);
    //     root.right = helper(preorder, inorder, separator+1, end);

    //     return root;
    // }

        HashMap<Integer, Integer> map = new HashMap<>();

    public int findIDX(int key){
        return map.get(key);
    }

    int idx = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        // Store inorder values and their indexes
        for(int i = 0; i < inorder.length; i++){
            map.put(inorder[i], i);
        }

        return helper(preorder, inorder, 0, inorder.length-1);
    }

    public TreeNode helper(int[] preorder, int[] inorder, int start, int end){

        if(idx == preorder.length || start > end){
            return null;
        }

        TreeNode root = new TreeNode(preorder[idx]);
        idx++;

        int separator = findIDX(root.val);

        root.left = helper(preorder, inorder, start, separator-1);
        root.right = helper(preorder, inorder, separator+1, end);

        return root;
    }
}