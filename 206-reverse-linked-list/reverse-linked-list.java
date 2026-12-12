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
    public ListNode reverseList(ListNode head) {
        if(head == null){
            return head;
        }
       return helper(head);
    }

    public static ListNode helper(ListNode head){
        if(head.next == null){
            return head;
        }

        ListNode front_node = helper(head.next);

        head.next.next = head;
        head.next = null;

        return front_node;
    }
}