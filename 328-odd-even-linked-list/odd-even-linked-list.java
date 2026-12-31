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
    public ListNode oddEvenList(ListNode head){
        if(head == null || head.next == null){
            return head;
        }

        ListNode FP = head;
        ListNode SP = head.next;
        ListNode SubHead = SP;

        while(FP.next != null && FP.next.next != null){
            FP.next = SP.next;
            if(SP.next != null && SP != null){
                SP.next = SP.next.next;
            }
            FP = FP.next;
            SP = SP.next;
        }

        FP.next = SubHead;

        return head;
    }
}