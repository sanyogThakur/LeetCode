
import java.math.BigInteger;

class Solution {

    public static ListNode reverse(ListNode Head) {
        ListNode prev = null;
        ListNode curr = Head;

        while (curr != null) {
            ListNode nextNode = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextNode;
        }

        return prev;
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode H1 = reverse(l1);
        ListNode H2 = reverse(l2);

        ListNode Temp1 = H1;
        ListNode Temp2 = H2;

        BigInteger sum1 = BigInteger.ZERO;
        BigInteger sum2 = BigInteger.ZERO;

        while (Temp1 != null) {
            sum1 = sum1.multiply(BigInteger.TEN)
                       .add(BigInteger.valueOf(Temp1.val));
            Temp1 = Temp1.next;
        }

        while (Temp2 != null) {
            sum2 = sum2.multiply(BigInteger.TEN)
                       .add(BigInteger.valueOf(Temp2.val));
            Temp2 = Temp2.next;
        }

        BigInteger Total = sum1.add(sum2);

        BigInteger Last = Total.remainder(BigInteger.TEN);
        Total = Total.divide(BigInteger.TEN);

        ListNode newHead = new ListNode(Last.intValue());
        ListNode Temp = newHead;

        while (Total.compareTo(BigInteger.ZERO) > 0) {
            Last = Total.remainder(BigInteger.TEN);

            Temp.next = new ListNode(Last.intValue());

            Total = Total.divide(BigInteger.TEN);
            Temp = Temp.next;
        }

        return newHead;
    }
}
