/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        return helper(root, new StringBuilder("")).toString();
    }

    public StringBuilder helper(TreeNode root, StringBuilder sb){
        if(root == null){
            return sb.append("n,");
        }

        sb.append(root.val);
        sb.append(",");

        helper(root.left, sb);
        helper(root.right, sb);

        return sb;
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data){
        idx = 0;
        TreeNode root = helper2(data);
        return root;
    }

    public int idx = 0;
    public TreeNode helper2(String data){
        if(idx >= data.length()){
            return null;
        }

        if(data.charAt(idx) == 'n'){
            idx += 2;
            return null;
        }

        int end = data.indexOf(',',idx);
        String value = data.substring(idx,end);

        TreeNode root = new TreeNode(Integer.parseInt(value));
        idx = end + 1;

        root.left = helper2(data);
        root.right = helper2(data);

        return root;
    }

}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));