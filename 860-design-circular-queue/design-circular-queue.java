class MyCircularQueue {

    int front = -1;
    int rear = -1;
    int[] arr;
    int n;
    int count;

    public MyCircularQueue(int k) {
        arr = new int[k];
        n=k;
        count=n;
    }
    
    public boolean enQueue(int value){
        if(isFull()){
            return false;
        }

        rear++;
        rear = (rear)%n;
        arr[rear] = value;
        count--;
        return true;
    }
    
    public boolean deQueue(){
        if(isEmpty()){
            return false;
        }

        front++;
        front = (front)%n;
        count++;
        return true;
    }
    
    public int Front(){
        if(isEmpty()){
            return -1;
        }

        int idx = (front+1)%n;
        return arr[idx];
    }
    
    public int Rear(){
        if(isEmpty()){
            return -1;
        }

        return arr[rear];
    }
    
    public boolean isEmpty(){
        if(count == n){
            return true;
        }

        return false;
    }
    
    public boolean isFull(){
        if(count == 0){
            return true;
        }
        
        return false;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */