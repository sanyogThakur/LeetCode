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
    public ListNode deleteDuplicates(ListNode head){
        if(head == null || head.next == null){
            return head;
        }
        
        ListNode Temp = head;
        ListNode DummyNode = new ListNode(-1);
        DummyNode.next = head;
        ListNode PrevTail = DummyNode;

        while(Temp != null){

            if(Temp.next != null && Temp.val == Temp.next.val){
                while(Temp.next != null && Temp.val == Temp.next.val){
                    Temp = Temp.next;
                }

                Temp = Temp.next;
            }else{
                PrevTail.next = Temp;
                PrevTail = PrevTail.next;
                Temp = Temp.next;
            }
            
        }

        PrevTail.next = null;

        return DummyNode.next;
    }
}