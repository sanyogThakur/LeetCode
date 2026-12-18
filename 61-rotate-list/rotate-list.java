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

    public static int findLength(ListNode head){
        ListNode Temp = head;
        int size = 1;

        while(Temp.next != null){
            Temp = Temp.next;
            size++;
        }
        return size;
    }

    public ListNode rotateRight(ListNode head, int k) {
        if(head == null || k == 0 || head.next == null){
            return head;
        }

        ListNode Dummy = new ListNode(-1);
        Dummy.next = head;
        int size = findLength(head);

        int rotation = k%size;
        if(rotation == 0){
            return head;
        }
        ListNode newTail = Dummy;
        ListNode Temp = head;
        int finalRotation = size-rotation+1;
        int i = 1;
        
        while(Temp.next != null){
            if(i != finalRotation){
                newTail = newTail.next;
                Temp = Temp.next;
                i++;
            }else{
                Temp = Temp.next;
            }
        }

        Temp.next = head;
        Dummy.next = newTail.next;
        newTail.next = null;

        return Dummy.next;
    }
}