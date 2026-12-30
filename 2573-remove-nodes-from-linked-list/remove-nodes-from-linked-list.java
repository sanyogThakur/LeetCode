/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeNodes(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }

        Stack<ListNode> s = new Stack<>();
        ListNode Temp = head;

        while(Temp != null){
            while(!s.isEmpty() && s.peek().val < Temp.val){
                s.pop();
            }

            s.push(Temp);
            Temp = Temp.next;
        }

        if(s.isEmpty()){
            return head;
        }

        ListNode Dummy = new ListNode(-1);

        while(!s.isEmpty()){
            ListNode newNode = s.pop();
            if(Dummy.next == null){
                newNode.next = null;
                Dummy.next = newNode;
            }else{
                ListNode PrevHead = Dummy.next;
                Dummy.next = newNode;
                newNode.next = PrevHead;
            }
        }

        return Dummy.next;
    }
}