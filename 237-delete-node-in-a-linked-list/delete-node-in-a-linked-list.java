/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) { val = x; }
 * }
 */
class Solution {
    public void deleteNode(ListNode node) {
        ListNode Temp = node;
        ListNode Prev = node;

        while(Temp.next != null){
            Temp.val = Temp.next.val;
            Prev = Temp;
            Temp = Temp.next;
        }

        Prev.next = null;
    }
}