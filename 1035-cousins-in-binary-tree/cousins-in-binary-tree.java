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
    public static class info{

        int Parent_val;
        int depth;

        info(){
            this.Parent_val = 0;
            this.depth = -1;
        }
    }

    public info info_Finder(TreeNode root, int key, info current_info){
        int depth = 0;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){
            int level = q.size();

            for(int i=1;i<=level;i++){
                TreeNode curr = q.remove();

                if(curr.left != null){
                    q.add(curr.left);
                }

                if(curr.right != null){
                    q.add(curr.right);
                }

                if(curr.left != null){
                    //I'm checking curr.left node not curr because i want save parent node value also.
                    if(curr.left.val == key){
                        current_info.Parent_val = curr.val;
                        current_info.depth = depth+1;
                        return current_info;
                    }
                }

                if(curr.right != null){
                    //I'm checking curr.right node not curr because i want save parent node value also.
                    if(curr.right.val == key){
                        current_info.Parent_val = curr.val;
                        current_info.depth = depth+1;
                        return current_info;
                    }
                }
            }
            depth++;
        }
        return current_info;
    }

    public boolean isCousins(TreeNode root, int x, int y) {
        info xinfo = info_Finder(root, x, new info());
        info yinfo = info_Finder(root, y, new info());

        if(xinfo.depth == -1 || yinfo.depth == -1) {
            return false;
        }

        if(xinfo.Parent_val == yinfo.Parent_val){
            return false;
        }

        if(xinfo.depth != yinfo.depth){
            return false;
        }

        return true;
    }
}