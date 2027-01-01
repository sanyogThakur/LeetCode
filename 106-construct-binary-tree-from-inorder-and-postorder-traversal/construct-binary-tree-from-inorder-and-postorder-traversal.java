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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        // Only one node, so it is the whole tree
        if(postorder.length == 1){
            return new TreeNode(postorder[0]);
        }

        // Stores value -> its position in inorder, so we can find the root quickly
        HashMap<Integer, Integer> inmap = new HashMap<>();

        for(int i=0;i<inorder.length;i++){
            inmap.put(inorder[i], i);
        }

        int inEnd = inorder.length-1;
        int postEnd = postorder.length-1;

        // Start with the full range of both arrays
        return helper(inorder, 0, inEnd, postorder, 0, postEnd, inmap);
    }

    public TreeNode helper(int[] inorder, int inStart, int inEnd, int[] postorder, int postStart, int postEnd, HashMap<Integer, Integer> inmap){
        // Empty section means there is no node here
        if(postStart > postEnd){
            return null;
        }

        // The last element of the postorder section is the root
        TreeNode newNode = new TreeNode(postorder[postEnd]);

        // Position of the root in inorder
        int idx = inmap.get(newNode.val);
        int leftPart = idx-1;    // where the left side ENDS in inorder
        int rightPart = idx+1;   // where the right side STARTS in inorder

        // CHANGED (new line): number of nodes on the left side.
        // We need this count to cut the postorder array.
        int leftSize = idx - inStart;

        // CHANGED: left side of postorder ends at postStart + leftSize - 1 (not leftPart).
        // CHANGED: inmap is now passed to the call.
        newNode.left = helper(inorder, inStart, leftPart, postorder, postStart, postStart + leftSize - 1, inmap);

        // CHANGED: right side of postorder starts at postStart + leftSize (not leftPart+1).
        // It ends at postEnd-1 because postEnd is the root.
        // CHANGED: inmap is now passed to the call.
        newNode.right = helper(inorder, rightPart, inEnd, postorder, postStart + leftSize, postEnd-1, inmap);

        return newNode;
    }
}