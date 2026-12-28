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
class Solution{
    public ListNode removeElements(ListNode head, int val){
        if(head == null){
            return head;
        }
        ListNode Dummy = new ListNode(-1);
        Dummy.next = head;
        ListNode PrevTail = Dummy;
        ListNode Temp = head;

        while(Temp != null){
            if(Temp.val == val){
                Temp = Temp.next;
            }else{
                PrevTail.next = Temp;
                PrevTail = Temp;
                Temp = Temp.next;
            }
        }

        PrevTail.next = Temp;

        return Dummy.next;
    }
}