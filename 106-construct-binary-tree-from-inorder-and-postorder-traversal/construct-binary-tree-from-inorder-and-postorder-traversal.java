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

        // Stores its position in inorder, so we can find the root quickly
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

        // Why do we need leftSize?
        // idx is the root's position in INORDER only, so we cannot use it to cut POSTORDER.
        // What stays the same in both arrays is the NUMBER of nodes on the left side.
        // So we count them from inorder: leftSize = idx - inStart.
        //
        // leftSize is a count, not an index. No loop is needed to find the index:
        //   left part in postorder  : postStart            to  postStart + leftSize - 1
        //   right part in postorder : postStart + leftSize to  postEnd - 1
        //
        // "-1" in the left part: postStart itself is already the first element.
        // "-1" in the right part: postEnd is the root, so we skip it.
        int leftSize = idx - inStart;

        //This question was hard because of boundary cases. Please dry run boundary cases for both the left inorder, postorder, and right inorder and postorder.
        newNode.left = helper(inorder, inStart, leftPart, postorder, postStart, postStart + leftSize - 1, inmap);

        //This question was hard because of boundary cases. Please dry run boundary cases for both the left inorder, postorder, and right inorder and postorder.
        newNode.right = helper(inorder, rightPart, inEnd, postorder, postStart + leftSize, postEnd-1, inmap);

        return newNode;
    }
}