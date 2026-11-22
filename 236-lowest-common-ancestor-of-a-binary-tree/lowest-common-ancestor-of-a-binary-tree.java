/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        /*
        if(root == null){
            return null;
        }

        if(root.val == p.val || root.val == q.val){
            return root;
        }

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if(left != null && right != null){
            return root;
        }

        return left == null ? right : left;
        */

        ArrayList<TreeNode> arr1 = new ArrayList<>();
        ArrayList<TreeNode> arr2 = new ArrayList<>();

        Path(root, arr1, p);
        Path(root, arr2, q);

        int idx = 0;
        while(idx < arr1.size() && idx < arr2.size()){
            if(arr1.get(idx) != arr2.get(idx)){
                break;
            }
            idx++;
        }

        return arr1.get(idx - 1);
    }

    public Boolean Path(TreeNode root, ArrayList<TreeNode> list, TreeNode key){
        if(root == null){
            return false;
        }

        if(root == key){
            list.add(root);
            return true;
        }

        list.add(root);
        Boolean Left = Path(root.left, list, key);
        Boolean Right = Path(root.right, list, key);

        if(Left == false && Right == false){
            list.remove(list.size()-1);
        }

        return Left || Right;
    }
}