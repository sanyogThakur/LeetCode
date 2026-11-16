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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        Deque<TreeNode> dq = new LinkedList<>();

        if(root == null){
            return result;
        }

        int flag = 0;
        dq.addLast(root);

        while(!dq.isEmpty()){
            int level_limit = dq.size();
            List<Integer> current_list = new ArrayList<>();

            for(int i=0;i<level_limit;i++){
                
                //Normal Flow
                if(flag == 0){
                    TreeNode current = dq.removeFirst();
                    current_list.add(current.val);

                    if(current.left != null){
                        dq.addLast(current.left);
                    }
                    if(current.right != null){
                        dq.addLast(current.right);
                    }
                }
                //Reverse Flow
                else{
                    TreeNode current = dq.removeLast();
                    current_list.add(current.val);

                    if(current.right != null){
                        dq.addFirst(current.right);
                    }

                    if(current.left != null){
                        dq.addFirst(current.left);
                    }
                }

            }
            if(flag == 0){
                flag = 1;
            }else{
                flag = 0;
            }
            result.add(current_list);
        }

        return result;
    }
}