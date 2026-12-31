/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution{
    public Node copyRandomList(Node head){
        Node Temp = head;
        Node nextNode;

        //Step 1 - Create Deep Copy of LL but Dont Assign Random Property.
        while(Temp != null){
            nextNode = Temp.next;
            Node newNode = new Node(Temp.val);
            Temp.next = newNode;
            newNode.next = nextNode;
            Temp = nextNode;
        }

        //Step 2 - Assign Random Property.
        Temp = head;

        while(Temp != null){
            if(Temp.random == null){
                Temp.next.random = null;
                Temp = Temp.next.next;
            }else{
                Node ran = Temp.random.next;
                Temp.next.random = ran;
                Temp = Temp.next.next;
            }
        }

        //Step 3 - Sperat
        Temp = head;
        Node Dummy = new Node(-1);
        Node PrevTail = Dummy;

        while(Temp != null){
            Node DeepCopy = Temp.next;
            Temp.next = Temp.next.next;
            PrevTail.next = DeepCopy;
            PrevTail = PrevTail.next;
            Temp = Temp.next;
        }

        return Dummy.next;
    }
}