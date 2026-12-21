class MyLinkedList {
     
    public static class Node {
        protected int val;
        protected Node next;

        Node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    protected Node Head = null;
    protected Node Tail = null;
    protected int size = 0;

    public MyLinkedList() {
        
    }
    
    public int get(int index) {
        if(Head == null || index < 0 || index >= size) {
            return -1;
        }

        Node Temp = Head;

        for(int i = 0; i <= index; i++) {
            if(i == index) {
                return Temp.val;
            } else {
                Temp = Temp.next;
            }
        }

        return -1;
    }
    
    public void addAtHead(int val) {
        Node newNode = new Node(val);

        if(Head == null) {
            Head = Tail = newNode;
            size++;
            return;
        }

        newNode.next = Head;
        Head = newNode;
        size++;
        return; 
    }
    
    public void addAtTail(int val) {
        Node newNode = new Node(val);

        if(Head == null) {
            Head = Tail = newNode;
            size++;
            return;
        }

        Tail.next = newNode;
        Tail = newNode;
        size++;
        return;
    }
    
    public void addAtIndex(int index, int val) {
        if(index < 0 || index > size) {
            return;
        }

        if(index == 0) {
            addAtHead(val);
            return;
        }

        if(index == size) {
            addAtTail(val);
            return;
        }

        Node Temp = Head;

        int idx = 0;
        while(idx < index - 1) {
            Temp = Temp.next;
            idx++;
        }

        Node nextNode = Temp.next;

        Node newNode = new Node(val);
        Temp.next = newNode;
        newNode.next = nextNode;
        size++;
        return;
    }
    
    public void deleteAtIndex(int index) {
        if(index < 0 || index >= size) {
            return;
        }

        if(index == 0) {
            Head = Head.next;
            size--;

            if(size == 0) {
                Tail = null;
            }

            return;
        }

        if(index == size - 1) {
            Node Temp = Head;

            for(int i = 0; i < index - 1; i++) {
                Temp = Temp.next;
            }

            Temp.next = null;
            Tail = Temp;
            size--;
            return;
        }

        Node Temp = Head;

        for(int i = 0; i < index - 1; i++) {
            Temp = Temp.next;
        }

        Temp.next = Temp.next.next;
        size--;
        return;
    }
}
/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */