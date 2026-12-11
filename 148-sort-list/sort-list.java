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
    public ListNode sortList(ListNode head) {

        if(head == null || head.next == null){
            return head;
        }

        return helper(head);
    }

    public static ListNode helper(ListNode head){
        if(head.next == null){
            return head;
        }

        ListNode Mid = MidCalculate(head);

        ListNode head2 = Mid.next;
        Mid.next = null;

        ListNode Left = helper(head);
        ListNode Right = helper(head2);

        return MainMerge(Left, Right);
    }

    public static ListNode MidCalculate(ListNode head){
        ListNode slow = head;
        ListNode fast = head.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    public static ListNode MainMerge(ListNode head1, ListNode head2){
        ListNode temp = new ListNode(-1);
        ListNode Mainhead = temp;

        while(head1 != null && head2 != null){
            if(head1.val < head2.val){
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            }else{
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }

        if(head1 != null){
            temp.next = head1;
        }

        if(head2 != null){
            temp.next = head2;
        }

        return Mainhead.next;
    }
}