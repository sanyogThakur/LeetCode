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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1 == null && list2 == null){
            return null;
        }
        
        if(list1 == null){
            return list2;
        }
        
        if(list2 == null){
            return list1;
        }
        
        ListNode Mainhead = null;

        if(list1.val <= list2.val){
            Mainhead = list1;
            list1 = list1.next;
        }else{
            Mainhead = list2;
            list2 = list2.next;
        }



        ListNode CurrentNode = Mainhead;

        while(list1 != null && list2 != null){
            if(list1.val <= list2.val){
                CurrentNode.next = list1;
                list1 = list1.next;
            }else{
                CurrentNode.next = list2;
                list2 = list2.next;
            }
            CurrentNode = CurrentNode.next;
        }

        //Remaining Element From List1
        if(list1 != null){
            CurrentNode.next = list1;
        }

        if(list2 != null){
            CurrentNode.next = list2;
        }

        
        return Mainhead;
    }
}