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
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> list = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();

        if(root == null){
            return list;
        }

        queue.add(root);

        while(!queue.isEmpty()){
            
            //level_size variable helps to Perform Operation Combinely On each level .
            int level_size = queue.size();
            double current_avg = 0.0;

            for(int i=0;i<level_size;i++){
                TreeNode current = queue.remove();
                current_avg += current.val;

                if(current.left != null){
                    queue.add(current.left);
                }

                if(current.right != null){
                    queue.add(current.right);
                }
            }

            list.add((current_avg)/level_size);
        }

        return list;
    }
}