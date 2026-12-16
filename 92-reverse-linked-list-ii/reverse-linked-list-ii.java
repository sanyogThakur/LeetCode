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
    public ListNode reverseBetween(ListNode head, int left, int right){

        //Create a dummy node to mark the head of this list.
        ListNode dummy = new ListNode(-1);
        dummy.next = head;

        //make markers for currentNode and for the node before reversing
        ListNode leftPrev = dummy;
        ListNode currNode = head;

        for(int i=0;i<left-1;i++){
            leftPrev = leftPrev.next;
            currNode = currNode.next;
        }

        //make a marker to node where we start reversing 
        ListNode subListHead = currNode;

        //Actaual Reversing
        ListNode prev = null;

        for(int i=0;i<=right-left;i++){
            ListNode nextNode = currNode.next;
            currNode.next = prev;
            prev = currNode;
            currNode = nextNode;
        }
        
        //Join the last Pieces
        leftPrev.next = prev;
        subListHead.next = currNode;

        return dummy.next;

    }
}