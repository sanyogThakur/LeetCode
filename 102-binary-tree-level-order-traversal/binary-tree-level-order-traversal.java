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
    public List<List<Integer>> levelOrder(TreeNode root) {

        /* My Code

        // Storing Each Level Node's.
        Queue<TreeNode> q1 = new LinkedList<>();

        // Storing Answer.
        List<List<Integer>> arr = new ArrayList<>();

        // Storing Current Answer.
        List<Integer> arr2 = new ArrayList<>();

        if(root == null){
            return arr;
        }

        q1.add(root);
        q1.add(null);

        while(true){
            TreeNode current = q1.remove();
            if(current == null){
                arr.add(new ArrayList<>(arr2));
                if(q1.isEmpty()){
                    break;
                }
                q1.add(current);
                arr2.clear();
            }else{
                arr2.add(current.val);

                if(current.left != null){
                    q1.add(current.left);
                }

                if(current.right != null){
                    q1.add(current.right);
                }
            }
        }
        return arr;
        */

        List<List<Integer>> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();

        if(root == null){
            return result;
        }

        queue.add(root);

        while(!queue.isEmpty()){
            int limit = queue.size();
            List<Integer> list = new ArrayList<Integer>();

            for(int i=0;i<limit;i++){
                TreeNode current = queue.remove();
                list.add(current.val);
                
                if(current.left != null){
                    queue.add(current.left);
                }
                if(current.right != null){
                    queue.add(current.right);
                }
            }

            result.add(list);
        }

        return result;
    }
}