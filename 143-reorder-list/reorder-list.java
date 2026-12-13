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

    public static ListNode MidCalculate(ListNode head){
        ListNode slow = head;
        ListNode fast = head.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    public static ListNode Reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;
        ListNode nextNode;

        while(curr != null){
            nextNode = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextNode;
        }

        return prev;
    }

    public void reorderList(ListNode head) {
        ListNode Mid = MidCalculate(head);

        ListNode head2 = Reverse(Mid.next);
        Mid.next = null;

        ListNode temp1 = head;
        ListNode temp2 = head2;

        ListNode curr = new ListNode(-1);

        while(temp1 != null && temp2 != null){
            curr.next = temp1;
            curr = curr.next;
            temp1 = temp1.next;

            curr.next = temp2;
            curr = curr.next;
            temp2 = temp2.next;
        }

        if(temp1 != null){
            curr.next = temp1;
        }

        if(temp2 != null){
            curr.next = temp2;
        }
    }
}