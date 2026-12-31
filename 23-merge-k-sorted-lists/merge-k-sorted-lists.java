/**
 * Definition for singly-linked list.
 * public class ListNode{
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
 
class Solution{
    //Method-1

    // public ListNode mergeKLists(ListNode[] lists){
    //     if(lists.length == 0){
    //         return null;
    //     }else if(lists.length == 1){
    //         return lists[0];
    //     }

    //     ListNode MainList;
    //     int j=0;
    //     do{
    //         MainList = lists[j];
    //         j++;
    //     }while(MainList == null && j < lists.length);

    //     if(MainList == null){
    //         return null;
    //     }
         
    //     ListNode Temp1 = MainList;

    //     for(int i=j; i<lists.length; i++){
    //         ListNode currList = lists[i];
    //         if(currList == null){
    //             continue;
    //         }
    //         ListNode Temp2 = currList;
    //         ListNode Dummy = new ListNode(-1);
    //         ListNode PrevTail = Dummy;

    //         while(Temp1 != null && Temp2 != null){
    //             if(Temp1.val <= Temp2.val){
    //                 PrevTail.next = Temp1;
    //                 PrevTail = PrevTail.next;
    //                 Temp1 = Temp1.next;
    //             }else{
    //                 PrevTail.next = Temp2;
    //                 PrevTail = PrevTail.next;
    //                 Temp2 = Temp2.next;
    //             }
    //         }

    //         if(Temp1 != null){
    //             PrevTail.next = Temp1;
    //         }

    //         if(Temp2 != null){
    //             PrevTail.next = Temp2;
    //         }
            
    //         MainList = Dummy.next;
    //         Temp1 = MainList;
    //     }

    //     return MainList;
    // }





    //Method - 2
    public ListNode mergeKLists(ListNode[] lists){
        if(lists.length == 0){
            return null;
        }else if(lists.length == 1){
            return lists[0];
        }

        return helper(lists, 0, lists.length-1);
    }

    public ListNode helper(ListNode[] arr, int start, int end){
        if(start == end){
            return arr[start];
        }

        int Mid = (start+end)/2;

        ListNode left = helper(arr, start, Mid);
        ListNode right = helper(arr, Mid+1, end);

        return MainMerge(left, right);
    }

    public ListNode MainMerge(ListNode left, ListNode right){
        ListNode Temp1 = left;
        ListNode Temp2 = right;
        ListNode Dummy = new ListNode(-1);
        ListNode PrevTail = Dummy;

        while(Temp1 != null && Temp2 != null){
            if(Temp1.val <= Temp2.val){
                PrevTail.next = Temp1;
                Temp1 = Temp1.next;
                PrevTail = PrevTail.next;
            }else{
                PrevTail.next = Temp2;
                Temp2 = Temp2.next;
                PrevTail = PrevTail.next;
            }
        }

        if(Temp1 != null){
            PrevTail.next = Temp1;
        }

        if(Temp2 != null){
            PrevTail.next = Temp2;
        }

        return Dummy.next;
    }
}