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

    /*
        //Method 1

        if(root == null){
            return true;
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root.left);
        q.add(root.right);

        while(!q.isEmpty()){
            int level_limit = q.size();
            for(int i=1;i<=level_limit/2;i++){

                TreeNode first = q.remove();
                TreeNode second = q.remove();
                
                if(first == null && second == null){
                    continue;
                }

                if(first == null || second == null){
                    return false;
                }

                if(first.val != second.val){
                    return false;
                }

                //Adding Nodes in Queue.
                q.add(first.left);
                q.add(second.right);
                q.add(first.right);
                q.add(second.left);
            }
        }
        return true;
        */
    
    // Method-2
    public boolean isSymmetric(TreeNode root) {
        return isMirror(root.left, root.right); 
    }

    Boolean isMirror(TreeNode t1, TreeNode t2){
        if(t1 == null && t2 == null){
            return true;
        }
        
        if(t1 == null || t2 == null){
            return false;
        }

        if(t1.val != t2.val){
            return false;
        }

        return isMirror(t1.left, t2.right) && isMirror(t1.right, t2.left);
    }
}