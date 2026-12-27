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
    public ListNode swapPairs(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }

        ListNode DummyNode = new ListNode(-1);
        DummyNode.next = head;
        ListNode Tail = DummyNode;

        ListNode Swap1 = head;
        ListNode Swap2 = head.next;

        while(Swap1 != null && Swap2 != null){
            Swap1.next = Swap2.next;
            Swap2.next = Swap1;
            Tail.next = Swap2;

            Tail = Swap1;
            Swap1 = Swap1.next;
            if(Swap1 != null){
                Swap2 = Swap1.next;
            }
        }

        return DummyNode.next;
    }
}