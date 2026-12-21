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
    public int numComponents(ListNode head, int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        Boolean Prev = false;
        ListNode Temp = head;
        int Ans = 0;

        while(Temp != null){
            if(set.contains(Temp.val)){
                if(Prev == false){
                    Prev = true;
                    Temp = Temp.next;
                    Ans++;
                }else{
                    Temp = Temp.next;
                }
            }else{
                Prev = false;
                Temp = Temp.next;
            }
        }

        return Ans;
    }
}