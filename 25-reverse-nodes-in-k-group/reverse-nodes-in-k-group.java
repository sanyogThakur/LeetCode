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





    public ListNode reverseList(ListNode head){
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






    public ListNode reverseKGroup(ListNode head, int k){
        if(head == null || k <= 1){
            return head;
        }

        ListNode Dummy = new ListNode(-1);
        Dummy.next = head;
        ListNode nextNode = null;
        ListNode prevNode = Dummy;
        ListNode sublistHead = head;
        ListNode Temp = head;

        

        int i = 1;
        while(Temp != null){
            if(i%k == 0){
                nextNode = Temp.next;
                Temp.next = null;

                //Reverse SubPart.
                ListNode newHead = reverseList(sublistHead);

                //Join Reverse Part With Main List.
                prevNode.next = newHead;
                sublistHead.next = nextNode;

                prevNode = sublistHead;
                sublistHead = nextNode;
                Temp = nextNode;
                i++;
                continue;
            }

            Temp = Temp.next;
            i++;
        }

        return Dummy.next;
    }
}