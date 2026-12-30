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
    //Method 1

    // public ListNode removeNodes(ListNode head) {
    //     if(head == null || head.next == null){
    //         return head;
    //     }

    //     Stack<ListNode> s = new Stack<>();
    //     ListNode Temp = head;

    //     while(Temp != null){
    //         while(!s.isEmpty() && s.peek().val < Temp.val){
    //             s.pop();
    //         }

    //         s.push(Temp);
    //         Temp = Temp.next;
    //     }

    //     ListNode Dummy = new ListNode(-1);

    //     while(!s.isEmpty()){
    //         ListNode newNode = s.pop();
    //         if(Dummy.next == null){
    //             newNode.next = null;
    //             Dummy.next = newNode;
    //         }else{
    //             ListNode PrevHead = Dummy.next;
    //             Dummy.next = newNode;
    //             newNode.next = PrevHead;
    //         }
    //     }

    //     return Dummy.next;
    //}


    //Method 2
    public static ListNode removeNodes(ListNode head){
        if(head == null || head.next == null){
            return head;
        }

        ListNode newHead = reverse(head);
        ListNode Temp = newHead;
        ListNode Dummy = new ListNode(-1);

        while(Temp != null){
            if(Dummy.next == null){
                ListNode nextNode = Temp.next;
                Temp.next = null;
                Dummy.next = Temp;
                Temp = nextNode;
            }else if(Temp.val >= Dummy.next.val){
                ListNode nextNode = Temp.next;
                ListNode PrevHead = Dummy.next;
                Dummy.next = Temp;
                Temp.next = PrevHead;
                Temp = nextNode;
            }else{
                Temp = Temp.next;
            }
        }

        return Dummy.next;
    }
    
    public static ListNode reverse(ListNode head){
        ListNode Prev = null;
        ListNode Curr = head;

        while(Curr != null){
            ListNode nextNode = Curr.next;
            Curr.next = Prev;
            Prev = Curr;
            Curr = nextNode;
        }

        return Prev;
    }
}