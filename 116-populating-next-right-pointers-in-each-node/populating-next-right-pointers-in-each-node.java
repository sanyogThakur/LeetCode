/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
        /*
        if(root == null){
            return root;
        }
        
        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){
            int level_limit = q.size();

            for(int i=0;i<level_limit;i++){
                Node current = q.remove();
                
                if(current.left != null){
                    q.add(current.left);
                }

                if(current.right != null){
                    q.add(current.right);
                }

                if(i == level_limit-1){
                    current.next = null;
                }else{
                    current.next = q.peek();
                }
                
            }
        }

        return root;
        */

        if(root == null){
            return root;
        }

        Node leftMost = root;
        
        while(leftMost.left != null){

            Node current = leftMost;

            while(current != null){
                current.left.next = current.right;
                if(current.next != null){
                    current.right.next = current.next.left;
                }
                current = current.next;
            }
            leftMost = leftMost.left;
        }

        return root;
    }
}