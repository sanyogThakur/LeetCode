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
    public ListNode partition(ListNode head, int x) {
        ListNode Temp = head;
        ListNode Dummy1 = new ListNode(-1);
        ListNode Dummy2 = new ListNode(-1);
        ListNode PrevTail1 = Dummy1;
        ListNode PrevTail2 = Dummy2;

        while(Temp != null){
            if(Temp.val < x){
                ListNode newNode = new ListNode(Temp.val);
                PrevTail1.next = newNode;
                Temp = Temp.next;
                PrevTail1 = PrevTail1.next;
            }else{
                ListNode newNode = new ListNode(Temp.val);
                PrevTail2.next = newNode;
                Temp = Temp.next;
                PrevTail2 = PrevTail2.next;
            }
        }

        PrevTail1.next = Dummy2.next;

        return Dummy1.next;

    }
}